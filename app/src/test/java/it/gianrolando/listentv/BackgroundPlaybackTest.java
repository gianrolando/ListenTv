package it.gianrolando.listentv;

import static org.junit.Assert.*;

import androidx.media3.common.Player;
import org.junit.Test;

public class BackgroundPlaybackTest {
  @Test
  public void bufferingStillCountsAsActiveListening() {
    assertTrue(BackgroundPlayback.active(true, Player.STATE_BUFFERING));
    assertTrue(BackgroundPlayback.active(true, Player.STATE_READY));
  }

  @Test
  public void pauseStopAndEndDoNotKeepPlaybackActive() {
    assertFalse(BackgroundPlayback.active(false, Player.STATE_READY));
    assertFalse(BackgroundPlayback.active(false, Player.STATE_BUFFERING));
    assertFalse(BackgroundPlayback.active(true, Player.STATE_IDLE));
    assertFalse(BackgroundPlayback.active(true, Player.STATE_ENDED));
  }
}
