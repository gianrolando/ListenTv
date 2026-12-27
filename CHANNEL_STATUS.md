# Channel source verification — 2026-12-27

All 51 built-in entries were checked against their existing official resolver inputs.
49 returned valid DASH manifests or HLS master/media playlists. K2 and Frisbee failed
with HTTP 504 on both official HLS and DASH alternatives. Their catalog entries remain
available for retry; no third-party replacement stream is substituted.

The current URLs are resolved at playback time, including fresh guest configuration
and signed links where supplied. Expiring URLs and authorization tokens are not stored
in this report or bundled as channel replacements.

These are source/manifest checks, not decrypted playback, licence-acquisition or
physical Android Auto tests. HLS encryption tags can also describe ordinary AES-128,
so they are not reported as proof of Widevine.

| Channel | Provider | Result | Manifest | CDN host |
| --- | --- | --- | --- | --- |
| Rai 1 | rai | Reachable | HLS | raiuno1-live.akamaized.net |
| Rai 2 | rai | Reachable | HLS | raidue1-push.cdn.netrw.it |
| Rai 3 | rai | Reachable | HLS | raitre1-push.cdn.netrw.it |
| Rai News 24 | rai | Reachable | HLS | rainews1-live.akamaized.net |
| Rai Sport | rai | Reachable | HLS | raisport1-push.cdn.netrw.it |
| Rai 4K | rai | Reachable | HLS | raievent10-elem-live.akamaized.net |
| Rai 4 | rai | Reachable | HLS | raiquattro1-push.cdn.netrw.it |
| Rai 5 | rai | Reachable | HLS | raicinque1-push.cdn.netrw.it |
| Rai Movie | rai | Reachable | HLS | raimovie1-live.akamaized.net |
| Rai Premium | rai | Reachable | HLS | raipremium1-push.cdn.netrw.it |
| Rai Storia | rai | Reachable | HLS | raistoria1-push.cdn.netrw.it |
| Italiana | rai | Reachable | HLS | raiscuola1-push.cdn.netrw.it |
| Rai Yoyo | rai | Reachable | HLS | raiyoyo1-push.cdn.netrw.it |
| Rai Gulp | rai | Reachable | HLS | raigulp1-push.cdn.netrw.it |
| Rete 4 | mediaset | Reachable | DASH | live03p-col.msf.cdn.mediaset.net |
| Canale 5 | mediaset | Reachable | DASH | live03p-col.msf.cdn.mediaset.net |
| Italia 1 | mediaset | Reachable | DASH | live03p-col.msf.cdn.mediaset.net |
| TGcom24 | mediaset | Reachable | DASH | live03-col.msf.cdn.mediaset.net |
| 20 Mediaset | mediaset | Reachable | DASH | live03p-col.msf.cdn.mediaset.net |
| Iris | mediaset | Reachable | DASH | live03p-col.msf.cdn.mediaset.net |
| La5 | mediaset | Reachable | DASH | live03p-col.msf.cdn.mediaset.net |
| Mediaset Extra | mediaset | Reachable | DASH | live03p-col.msf.cdn.mediaset.net |
| Focus | mediaset | Reachable | DASH | live03p-col.msf.cdn.mediaset.net |
| Top Crime | mediaset | Reachable | DASH | live03p-col.msf.cdn.mediaset.net |
| Italia 2 | mediaset | Reachable | DASH | live03p-col.msf.cdn.mediaset.net |
| Cine34 | mediaset | Reachable | DASH | live03p-col.msf.cdn.mediaset.net |
| 27 Twentyseven | mediaset | Reachable | DASH | live03p-col.msf.cdn.mediaset.net |
| Boing | mediaset | Reachable | DASH | live03p-col.msf.cdn.mediaset.net |
| Cartoonito | mediaset | Reachable | DASH | live03p-col.msf.cdn.mediaset.net |
| TV8 | sky | Reachable | HLS | hlslive-web-gcdn-skycdn-it.akamaized.net |
| NOVE | discovery | Reachable | HLS | streaming.aurora.enhanced.live |
| Real Time | discovery | Reachable | HLS | streaming.aurora.enhanced.live |
| DMAX | discovery | Reachable | HLS | streaming.aurora.enhanced.live |
| Giallo | discovery | Reachable | HLS | streaming.aurora.enhanced.live |
| Food Network | discovery | Reachable | HLS | streaming.aurora.enhanced.live |
| HGTV | discovery | Reachable | HLS | streaming.aurora.enhanced.live |
| Discovery | discovery | Reachable | HLS | streaming.aurora.enhanced.live |
| Discovery Turbo | discovery | Reachable | HLS | streaming.aurora.enhanced.live |
| Warner TV | discovery | Reachable | HLS | streaming.aurora.enhanced.live |
| K2 | discovery | HTTP 504 — upstream unavailable | HLS / DASH | Official Aurora stream endpoints |
| Frisbee | discovery | HTTP 504 — upstream unavailable | HLS / DASH | Official Aurora stream endpoints |
| Sky TG24 | sky | Reachable | HLS | hlslive-web-gcdn-skycdn-it.akamaized.net |
| Cielo | sky | Reachable | HLS | hlslive-web-gcdn-skycdn-it.akamaized.net |
| La7 | la7 | Reachable | DASH | d15umi5iaezxgx.cloudfront.net |
| La7 Cinema | la7 | Reachable | DASH | d15umi5iaezxgx.cloudfront.net |
| San Marino RTV | sanmarino | Reachable | HLS | smrtvlive.b-cdn.net |
| San Marino RTV Sport | sanmarino | Reachable | HLS | smrtvlive.b-cdn.net |
| TV2000 | tv2000 | Reachable | HLS | hls.live2.meride.tv |
| Sportitalia | sportitalia | Reachable | HLS | origin-003.b-cdn.net |
| Il Sole 24 Ore TV | sole24 | Reachable | HLS | ilsole24ore-radiovisual.akamaized.net |
| Telecapodistria | rtvslo | Reachable | HLS | cdn-live.rtvslo.si |
