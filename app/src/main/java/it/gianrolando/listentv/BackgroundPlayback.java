package it.gianrolando.listentv;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import androidx.media3.common.Player;

/** User-controlled battery access and lifecycle policy for screen-off listening. */
final class BackgroundPlayback {
  static boolean active(boolean playWhenReady, int state) {
    return playWhenReady && (state == Player.STATE_READY || state == Player.STATE_BUFFERING);
  }

  static boolean optimized(Context context) {
    PowerManager power = context.getSystemService(PowerManager.class);
    return power != null && !power.isIgnoringBatteryOptimizations(context.getPackageName());
  }

  static boolean restricted(Context context) {
    if (Build.VERSION.SDK_INT < 28) return false;
    ActivityManager manager = context.getSystemService(ActivityManager.class);
    return manager != null && manager.isBackgroundRestricted();
  }

  static void openSettings(Activity activity) {
    Intent intent =
        optimized(activity)
            ? new Intent(
                Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS,
                Uri.parse("package:" + activity.getPackageName()))
            : new Intent(
                Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                Uri.parse("package:" + activity.getPackageName()));
    try {
      activity.startActivity(intent);
    } catch (android.content.ActivityNotFoundException | SecurityException unavailable) {
      activity.startActivity(
          new Intent(
              Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
              Uri.parse("package:" + activity.getPackageName())));
    }
  }
}
