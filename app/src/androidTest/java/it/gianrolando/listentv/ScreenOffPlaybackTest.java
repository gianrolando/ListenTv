package it.gianrolando.listentv;

import static org.junit.Assert.*;

import android.app.Activity;
import android.app.Instrumentation;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.os.SystemClock;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.session.MediaBrowser;
import androidx.media3.session.MediaController;
import androidx.media3.session.SessionToken;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BooleanSupplier;
import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Test;
import org.junit.runner.RunWith;

/** Exercises the production media service across Home, screen off and controller disconnects. */
@RunWith(AndroidJUnit4.class)
@androidx.annotation.OptIn(markerClass = androidx.media3.common.util.UnstableApi.class)
public class ScreenOffPlaybackTest {
  private final Instrumentation instrumentation = InstrumentationRegistry.getInstrumentation();
  private ListenableFuture<MediaBrowser> connection;
  private MediaBrowser browser;

  private void connect(Context context) throws Exception {
    instrumentation.runOnMainSync(
        () ->
            connection =
                new MediaBrowser.Builder(
                        context,
                        new SessionToken(
                            context, new ComponentName(context, PlaybackService.class)))
                    .buildAsync());
    browser = connection.get(30, TimeUnit.SECONDS);
  }

  private void disconnect() {
    instrumentation.runOnMainSync(
        () -> {
          MediaController.releaseFuture(connection);
          connection = null;
          browser = null;
        });
  }

  private void await(BooleanSupplier condition) throws Exception {
    long deadline = SystemClock.elapsedRealtime() + 45000;
    AtomicBoolean done = new AtomicBoolean();
    while (SystemClock.elapsedRealtime() < deadline) {
      instrumentation.runOnMainSync(() -> done.set(condition.getAsBoolean()));
      if (done.get()) return;
      SystemClock.sleep(250);
    }
    fail("Playback did not reach the expected state");
  }

  private void shell(String command) throws Exception {
    try (android.os.ParcelFileDescriptor result =
            instrumentation.getUiAutomation().executeShellCommand(command);
        java.io.InputStream input =
            new android.os.ParcelFileDescriptor.AutoCloseInputStream(result)) {
      byte[] buffer = new byte[1024];
      while (input.read(buffer) != -1) {}
    }
  }

  @Test
  public void keepsPlayingWithScreenOffAndAfterActivityFinishes() throws Exception {
    Context context = instrumentation.getTargetContext();
    var preferences = context.getSharedPreferences("catalog", Context.MODE_PRIVATE);
    String original = preferences.getString("custom", "[]");
    boolean offered = preferences.getBoolean("background_setup_offered", false);
    JSONObject channel =
        new JSONObject()
            .put("id", "screen-off-probe")
            .put("name", "Screen-off probe")
            .put(
                "url",
                "https://raw.githubusercontent.com/gianrolando/ListenTv/main/app/src/androidTest/assets/silence.wav");
    assertTrue(
        preferences
            .edit()
            .putString("custom", new JSONArray().put(channel).toString())
            .putBoolean("background_setup_offered", true)
            .commit());
    Activity activity = null;
    try {
      shell("input keyevent KEYCODE_WAKEUP");
      shell("wm dismiss-keyguard");
      activity =
          instrumentation.startActivitySync(
              new Intent(context, MainActivity.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
      connect(context);
      instrumentation.runOnMainSync(
          () -> {
            browser.setRepeatMode(Player.REPEAT_MODE_ONE);
            browser.setMediaItem(new MediaItem.Builder().setMediaId("screen-off-probe").build());
            browser.prepare();
            browser.play();
          });
      await(() -> browser.isPlaying());
      disconnect();
      shell("input keyevent KEYCODE_HOME");
      shell("input keyevent KEYCODE_SLEEP");
      SystemClock.sleep(30000);
      assertFalse(
          "The display must be off", context.getSystemService(PowerManager.class).isInteractive());
      connect(context);
      await(
          () ->
              browser.isPlaying()
                  && browser.getCurrentMediaItem() != null
                  && browser.getCurrentMediaItem().mediaId.equals("screen-off-probe"));
      boolean foreground =
          context
              .getSystemService(android.app.ActivityManager.class)
              .getRunningServices(Integer.MAX_VALUE)
              .stream()
              .anyMatch(
                  service ->
                      service.service.getClassName().equals(PlaybackService.class.getName())
                          && service.foreground);
      assertTrue("Playback must have a foreground media service", foreground);
      AtomicReference<Long> first = new AtomicReference<>();
      instrumentation.runOnMainSync(() -> first.set(browser.getCurrentPosition()));
      SystemClock.sleep(1200);
      AtomicReference<Long> second = new AtomicReference<>();
      instrumentation.runOnMainSync(() -> second.set(browser.getCurrentPosition()));
      assertNotEquals(
          "Audio position must advance while the screen is off", first.get(), second.get());
      Activity runningActivity = activity;
      instrumentation.runOnMainSync(runningActivity::finish);
      disconnect();
      SystemClock.sleep(5000);
      connect(context);
      await(
          () ->
              browser.isPlaying()
                  && browser.getCurrentMediaItem() != null
                  && browser.getCurrentMediaItem().mediaId.equals("screen-off-probe"));
      instrumentation.runOnMainSync(() -> browser.pause());
      await(() -> !browser.isPlaying());
      android.util.Log.i(
          "ListenTvBackgroundTest",
          "SCREEN_OFF_PLAYBACK_OK: screen off, advancing audio, activity finished and pause"
              + " verified");
    } finally {
      if (browser != null) {
        instrumentation.runOnMainSync(
            () -> {
              browser.stop();
              browser.clearMediaItems();
            });
        disconnect();
      }
      if (activity != null) {
        Activity closing = activity;
        instrumentation.runOnMainSync(closing::finish);
      }
      preferences
          .edit()
          .putString("custom", original)
          .putBoolean("background_setup_offered", offered)
          .commit();
      shell("input keyevent KEYCODE_WAKEUP");
      shell("wm dismiss-keyguard");
    }
  }
}
