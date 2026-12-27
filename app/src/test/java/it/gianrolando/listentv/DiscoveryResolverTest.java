package it.gianrolando.listentv;

import static org.junit.Assert.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 28)
public class DiscoveryResolverTest {
  @Test
  public void triesOfficialDashWhenHlsIsUnavailable() throws Exception {
    JSONArray streams =
        new JSONArray(
            "[{\"type\":\"hls\",\"url\":\"https://example.test/live.m3u8\"},"
                + "{\"type\":\"dash\",\"url\":\"https://example.test/live.mpd\"}]");
    List<String> requested = new ArrayList<>();
    var result =
        DiscoveryResolver.selectStream(
            streams,
            url -> {
              requested.add(url);
              if (url.endsWith("m3u8")) throw new IOException("HTTP 504");
              return "<MPD/>";
            });
    assertEquals("https://example.test/live.mpd", result.url());
    assertEquals(
        List.of("https://example.test/live.m3u8", "https://example.test/live.mpd"), requested);
  }

  @Test
  public void skipsProtectedAndInsecureAlternatives() throws Exception {
    JSONArray streams =
        new JSONArray(
            "[{\"type\":\"hls\",\"url\":\"https://example.test/paid.m3u8\",\"protection\":{\"drmEnabled\":true}},"
                + "{\"type\":\"hls\",\"url\":\"http://example.test/live.m3u8\"},"
                + "{\"type\":\"hls\",\"url\":\"https://example.test/live.m3u8\"}]");
    List<String> requested = new ArrayList<>();
    var result =
        DiscoveryResolver.selectStream(
            streams,
            url -> {
              requested.add(url);
              return "#EXTM3U\n#EXT-X-TARGETDURATION:4\n";
            });
    assertEquals(List.of("https://example.test/live.m3u8"), requested);
    assertNull(result.license());
  }

  @Test
  public void rejectsHtmlErrorPages() throws Exception {
    JSONArray streams =
        new JSONArray("[{\"type\":\"hls\",\"url\":\"https://example.test/live.m3u8\"}]");
    assertThrows(
        IOException.class,
        () -> DiscoveryResolver.selectStream(streams, url -> "<html>Unavailable</html>"));
  }
}
