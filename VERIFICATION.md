# Validation status

## Initial import — 2026-10-25

This repository starts from the TV Ascolto 0.1.0 source prototype, renamed to
`listentv` with the Java namespace and application ID `it.gianrolando.listentv`.
English is the default interface language; Italian translations are included.

Local checks: XML parsing, matching translation keys, Java package references,
resource references and repository contents. No Android SDK or usable JDK is
available locally, so compilation and Android lint are delegated to Actions.
The Actions run is the authoritative build result; it is not a device test.

The original prototype reported review of provider procedures and Media3
callback signatures. Those checks are inherited provenance, not new playback tests.

## Device tests still required

- Install and launch on API 23 and a recent Android version, in English and Italian.
- Play every broadcaster, including protected and unavailable streams.
- Listen with the screen off for at least 20 minutes and test notification controls.
- Test calls, navigation audio, audio focus and audio output disconnection.
- Browse and play from Android Auto without first opening the phone activity.
- Add/remove favorites and custom sources; test catalog updates and pagination.
- Test network loss, Wi-Fi/mobile changes, expired URLs and long pauses.
- Measure bandwidth for separate audio renditions and multiplexed streams.

Run interactive tests while parked or with Desktop Head Unit.

## Mediaset integration — 0.2.0

- Added 15 free-to-air Mediaset channel entries with stable catalog IDs.
- Checked the official station catalog and anonymous login response.
- Checked playback authorization, SMIL resolution and manifest HTTP availability
  for each listed Mediaset channel. This does not test decrypted audio playback.
- Selected DASH rather than FairPlay HLS and configured standard Widevine licensing.
- Account-only streams, subscription content and geographic restriction bypass
  are not implemented.
- Compilation and Android lint are checked by the commit's GitHub Actions run.
- Widevine license exchange and actual playback still require an Android device.

## Mediaset startup fix — 0.2.1

The homepage retrieved with the app user agent was approximately 6.7 MB, beyond
the previous 2 MiB response limit. The application metadata appeared near byte
3422 and the HTML head ended near byte 6931. The resolver now reads only the
head (128 KiB maximum) and keeps the existing limit for complete API responses.
Five JVM regression tests exercise the production bounded reader. The Actions
workflow runs these tests, APK compilation and Android lint. Device playback
and Widevine license exchange are still not validated by these checks.

## Mediaset selector/DRM fixes — 0.2.2

User testing of 0.2.1 found only Canale 5 and Italia 1 working and a process
crash on 20 Mediaset. Live API inspection reproduced a matching routing split:
12 failing channels used a selector host rejected by the app; the two working
channels used an accepted legacy host. 20 Mediaset used a legacy selector and
an additional CDN redirect. The source of the process crash is not established.

For all 15 channels, corrected requests returned HTTP 200 manifests; 14
protected channels advertised Widevine without PlayReady, and TGcom24 was
unencrypted. These checks do not exercise licenses, decoding or Android Auto.
Regression tests cover both selector generations, untrusted host rejection,
preservation of territory/quality filters, DRM compatibility checks and token
omission in diagnostic text. All prior bounded-read tests remain enabled.

The new local diagnostic report is intended to distinguish a remaining source
failure from a device player/DRM error or process crash. No native crash fix is
claimed until the affected device can be tested.

## Interface refresh — 0.3.0

Bundled 24 logos from official sources. Updated the app display name to
ListenTv, with a native dark UI, responsive grid, search/filter controls and
persistent playback panel. Added channel artwork to media metadata.

Stream-resolution code was not changed by this UI update. Existing regression
tests, compilation and lint remain in Actions. A separate emulator job captures
phone/tablet screenshots for visual review. Hardware audio/DRM playback and
Android Auto remain dependent on device validation.

## Stable release — 1.0.0

The owner confirmed that the app works. Streaming resolvers are unchanged.
Mediaset logos now use official MFE 560x560 originals, with transparent padding
cropped. Media artwork is composed at 512x512 rather than 256x256.
The diagnostics menu is removed; About includes offline copyright, license and
component notices. Release builds disable debugging and keep code shrinking
off to avoid introducing playback regressions.

CI runs release unit tests, release APK compilation and lint, plus emulator
phone/tablet screenshots from a separate UI test build. The unsigned release
is signed locally using a dedicated private PKCS12 key kept outside GitHub.
The final APK must pass apksigner verification after signing.
Repository visibility remains private; no public publication is authorized.

### Recorded release checks — 2026-10-26

- Source build commit: `e6a07e4e26beb4f369dd95e1438f160a951f64bd`.
- Private Actions run: https://github.com/gianrolando/ListenTv/actions/runs/40352952651.
- Release unit tests, release/debug compilation and release lint passed.
- Lint reported 0 errors and 9 warnings (dependency/SDK updates, crash-log persistence and media-service/backup declarations).
- APK identity: `it.gianrolando.listentv`, version 1.0.0 (6), minimum Android API 23; debugging disabled.
- Dedicated RSA-3072 release signature verified successfully with APK signature schemes v1, v2 and v3.
- Signing certificate SHA-256: `8f473cc34b872ae99d4e630ded22ec544a0c6440981c8774318908e8ab887795`.
- Signed APK SHA-256: `49bc47997bf9638c54fcdf3dce75aee3b9e0df00f64536dcc4a7301f5d58234f`.
- Offline license/credits assets verified in the signed APK.
- The later signing-script/documentation commit does not change the compiled app source.

## Expanded catalog — 1.1.0 (2026-10-26)

- Compared WorldLiveTV 1.2.14 discovery.py with its 2026-04-19 hotfix.
- Queried current RaiPlay live catalog: 15 entries, including Italiana and Rai 4K.
- All 15 Rai relinkers and manifests returned HTTP 200.
- Anonymous Discovery authorization and HLS manifests returned HTTP 200 for NOVE, Real Time, DMAX, Giallo, Food Network, HGTV, Discovery, Discovery Turbo and Warner TV.
- K2 and Frisbee guest authorization returned HTTP 200, but the supplied HLS and DASH manifests returned HTTP 504. This upstream limitation is documented rather than described as working playback.
- No live guest tokens or signed stream URLs are stored in the repository.
- Added regression coverage for Discovery authorization endpoint trust and unrecognized channel keys. Existing MediaSet/reader/crash-text tests remain unchanged.
- Runtime audio/DRM and Android Auto playback on physical hardware remain device checks; successful HTTP manifests alone do not validate them.
- The 1.0.0 private signing key is reused for the 1.1.0 APK.

### Recorded 1.1.0 release artifact

- Application source commit: `275a3242a055336601dcc2e2a132b6a4e78201b4`.
- Private Actions run: https://github.com/gianrolando/ListenTv/actions/runs/40378692540.
- Release unit tests, release/debug compilation and release lint passed.
- APK: ListenTv-1.1.0.apk, application ID `it.gianrolando.listentv`, version code 7, debugging disabled.
- APK SHA-256: `5293c2b59e13173632719898d3ac61cb40b06294fb66bbcf60367e0ff5c30dc2`.
- APK signature schemes v1, v2 and v3 verified. Certificate SHA-256 is unchanged from 1.0.0: `8f473cc34b872ae99d4e630ded22ec544a0c6440981c8774318908e8ab887795`.
- Offline GPL and component-credit assets verified in the final signed APK.
- A later verification-only commit does not change the compiled application source.
- Phone and tablet emulator capture job passed; reviewed color Rai logos, catalog count (46), and Discovery filter. Runtime capture contains no Java fatal exception.

## Catalog corrections — 1.2.0 (2026-10-26)

- Removed Rai Radio 2; retained stable IDs for all other existing channels.
- UI grouping is separate from playback-provider selection; TV8 uses the Sky
  resolver but appears under the requested Discovery filter.
- Added La7 Cinema, San Marino RTV and RTV Sport (48 entries total).
- Compared La7's live-la7cinema integration with the WorldLiveTV hotfix.
- La7 Cinema's live page, pre-authorization and DASH manifest returned HTTP 200.
- Both official San Marino player scripts, HLS masters and media playlists
  returned HTTP 200. URLs are resolved at runtime, not copied into the catalog.
- Added parser regression tests for signed-path preservation, escaped player
  source URLs, and rejection of insecure/credential-bearing sources.
- Uses the same stable release signing key; Android Auto hardware playback
  and Widevine license/decode remain physical-device checks.

### Recorded 1.2.0 release artifact

- Application source commit: `00fe38036233b588d4b3a8fef440c44731db1c9f`.
- Private Actions run: https://github.com/gianrolando/ListenTv/actions/runs/40387678722.
- Release unit tests, release/debug compilation and release lint passed.
- Signed APK version 1.2.0 (8), debugging disabled; APK SHA-256: `4ed796f3e5ea7a9ee32671a15c80cb6ba29a939180ac1cca11d0f016c9e4a003`.
- Signature schemes v1/v2/v3 verified; certificate is unchanged from stable 1.0.0 and 1.1.0 (`8f473cc34b872ae99d4e630ded22ec544a0c6440981c8774318908e8ab887795`).
- Offline GPL and component notices verified in the signed APK.
- A later documentation-only commit does not change compiled application source.
- Phone/tablet emulator preview passed; reviewed a 48-channel catalog with Rai Radio 2 removed and no Java fatal exception in the captured runtime log.

## On-air guide — 1.3.0 (2026-10-26)

- Inspected WorldLiveTV's current XMLTV source configuration and feed.
- Downloaded 724788 compressed bytes; 9015699 expanded bytes and 21889 programme entries at inspection.
- Confirmed official Italiana and Rai 4K daily schedule endpoints.
- XMLTV aliases map Rai News 24 and the legacy Motor Trend ID without mapping Italiana to obsolete Rai Scuola data.
- Tests cover explicit time-zone/DST offsets, exact programme boundaries, expired/missing entries, placeholders, aliases, XML entities, document-type rejection and byte limits.
- Guide requests use a separate bounded transport with an explicit redirect allowlist. HTTP is limited to the public guide mirror on Android 7+; no playback/DRM tokens enter guide requests.
- Media metadata updates replace metadata on the existing resolved item without changing its URI/DRM configuration.
- Physical Android Auto rendering and hardware playback remain device checks.

## Code review — 1.3.1 (2026-10-27)

Reviewed all production Java classes, manifest/resources, Gradle configuration,
unit tests, signing script and CI. Scope covers lifecycle, catalogue persistence,
playback/DRM resolution, network bounds, XML parsing, guide caching, UI and media library.

Corrections:
- Catalog snapshots are immutable and invalidated by the persisted custom-source value,
  so independent activity/service instances observe changes without rebuilding all channels.
- Favorite removal accompanies custom-source deletion. Catalog notifications ignore playback errors.
- Artwork encoding for library browsing runs outside the session thread and stream-resolution pool;
  pagination happens before artwork generation.
- UI updates reuse unchanged logos and avoid allocating selection backgrounds repeatedly.
- Cache entries are validated before publication; partial Rai daily refreshes retain usable cached slots.
- XML parsing ignores unknown-channel timestamps and rejects nested titles/schedule entries.
- Date parsers are strict, locale-independent and reused; test fixtures cover cache overflow and limits.
- The unused diagnostic report/crash subsystem and its synchronous disk writes were removed.
- Discovery can continue to an unprotected variant when another variant has unsupported DRM.
- All Java sources/tests use google-java-format 1.24.0; CI verifies formatting with a pinned checksum.

Robolectric regression tests exercise catalog cache invalidation across instances,
favorites/custom-source deletion, immutable snapshots and damaged persisted JSON.
Additional JVM cases cover partial guide merges, locale independence and XML nesting/byte bounds.
Build, lint and emulator results are recorded below.

These changes remove repeated work by construction; no numerical speedup or battery-life
claim is made without a physical-device benchmark. Android Auto hardware and broadcaster
availability remain subject to the device checks listed above.

### Recorded 1.3.1 verification

- Application source commit: `66971ab0e2ada96c690507b00c4f60c696f83412`.
- Private Actions run: https://github.com/gianrolando/ListenTv/actions/runs/40472745725.
- All 33 regression tests passed, including four Robolectric catalog cases.
- Release/debug compilation and pinned Java-format verification passed.
- Android lint: 0 errors, 8 warnings. These concern target/dependency updates,
  the intentional API 23 network-security fallback, the exported media browsing
  service required by external controllers, and Android 12 backup configuration.
  No warnings were hidden or disabled as part of this review. A Media3/target-SDK
  migration needs its own playback/device validation and is not bundled here.
- API 35 phone and tablet emulator checks passed with real guide data (4077 entries),
  current programme labels and the unchanged 48-channel catalog.
- Phone/tablet screenshots were inspected; the captured runtime contains no fatal exception.
- Signed APK: version 1.3.1 (10), debugging disabled; SHA-256:
  `a39561f912dbb3e85ab5a89a9e32daf17fe5e62c34458ce503090333dd00df51`.
- Stable RSA-3072 certificate unchanged; v1/v2/v3 signatures verified.
- Signed manifest version, removed diagnostic classes and bundled legal assets verified.
- GitHub repository visibility verified private; no release published.
- A subsequent documentation-only commit does not alter the tested application source.

## La7 live player migration — 1.3.3 (2026-10-28)

The official La7 and La7 Cinema pages now render Next.js flight data rather than the
legacy `dash` and `preTokenUrl` JavaScript variables. The previous resolver fails before
playback. Current player settings are under `configurazionePlayer` and supply separate
DASH/HLS URLs, the token endpoint and DRM content IDs (La7: 1; Cinema: 2).

Inspected the official player JavaScript and reproduced its public token requests:
`id`, `contentType=LIVE`, `v` timestamp. Both token endpoints and primary DASH manifests
returned HTTP 200; both manifests contain audio and advertise Widevine. No DRM licenses
were extracted or protections removed. Normal TLS checks and broadcaster restrictions
remain enforced. Widevine license/decode remains a physical-device check.

New parser tests cover escaped/split flight chunks, channel identity, signed query strings,
HTTPS/token/license host validation, unsupported formats, missing data and header injection.
No access tokens or complete official pages are committed.

The legacy La7 URLs redirect to `https://www.la7play.it/dirette/la7` and
`https://www.la7play.it/dirette/la7-cinema`. The resolver uses those current
pages directly and sends the new La7Play Origin/Referer for DRM requests.

### Recorded 1.3.3 verification

- Application source commit: `11413d3cbc559263c6483e50ec2254bf1a61e8b1`.
- Private Actions build: https://github.com/gianrolando/ListenTv/actions/runs/40678972297.
- All 39 regression tests passed; release/debug compilation and Java formatting passed.
- Release lint: 0 errors, 8 pre-existing warnings.
- Canonical pages, fresh guest tokens and primary audio-bearing Widevine manifests returned HTTP 200
  for both channels using the new La7Play Origin/Referer and application user agent.
- Signed APK version 1.3.3 (12); SHA-256: `2c9356ebf845669eba141dde9deb32401803e15be019feca67a5ea417dea5dde`.
- Stable RSA-3072 certificate and signature schemes v1/v2/v3 verified.
- Signed manifest version, new La7Play resolver strings and legal assets verified.
- Actual Widevine licensing/decoding on the user's phone remains to be confirmed.
- Documentation-only commits do not change the tested application source.

## Additional television channels — 1.4.0 (2026-10-28)

- Sportitalia: official site links to sportitalialive.it/sihd; fresh STREAM_URL is HLS with AAC audio.
- Sole TV: follow the official ilsole24ore.tv link s24ore.it/flussotv to its embed_by_id player,
  obtain the public Brightcove policy from the selected player and request current playback sources.
- Telecapodistria: RTV Slovenija getLiveStream/tv.kp1 returns a signed HLS URL; preserve its
  complete streamer prefix and expiring query on each playback request.
- All three master playlists returned HTTP 200 and advertised AAC audio at inspection.
- Sportitalia source procedure, Sole Brightcove flow and RTV channel API adapted from WorldLiveTV
  and verified against current official pages. No signed URLs or policy values bundled.
- New entries use separate broadcaster IDs, so they appear under Other and cannot be deleted as custom URLs.
- Sportitalia artwork is the 720-pixel current logo from Commons; Sole's official logo is 1382 pixels wide.
  Telecapodistria uses the official site's SVG rendered to a transparent 1600-pixel PNG.
- Complex vector artwork is rasterized at build preparation time, so runtime artwork rendering stays light.
- Regression coverage includes provider source parsing, signed RTV path/query preservation, HTTPS validation,
  protected Brightcove source rejection, catalog grouping and 512-pixel artwork output.

### Recorded 1.4.0 verification

- Application source commit: `fe1d47039df28e8d5976c2e719f4b551c9e1c4d0`.
- Private Actions run: https://github.com/gianrolando/ListenTv/actions/runs/40686397492.
- All 45 regression tests passed; release/debug compilation and Java formatting passed.
- Release lint: 0 errors, 8 pre-existing warnings; vector complexity warnings removed by preparing PNG artwork.
- Catalog validation: 51 unique built-in IDs; all three new broadcasters match the Other filter;
  TV8 remains immediately before NOVE within Discovery.
- Official pages/playback APIs, master/variant playlists and media segments checked using the
  application User-Agent. All fresh playlists returned HTTP 200 and sample segment requests HTTP 206.
- An older Telecapodistria link correctly expired; a fresh API-issued URL passed both playlist
  and segment checks. The app resolves it for every play request.
- Signed APK 1.4.0 (13), SHA-256: `1624f48d672ce9bc2c100f56c645755eff4e4c61753c33e4a2e4a0d00aad7585`.
- Same stable certificate and v1/v2/v3 signatures verified; signed version, channel names and legal assets checked.
- Device playback and Android Auto hardware remain user-device checks. No public release published.
- Documentation-only commits do not alter the tested application source.


## 1.4.1 Mediaset playback investigation — 2026-11-23

- Report: Mediaset channels stop shortly after playback begins. No device error log was supplied; no Android device is attached to this environment.
- Guest authorization and the current Widevine manifests for Canale 5, Italia 1, Rete 4 and La5 responded successfully. TGcom24 returned an unencrypted DASH manifest.
- The observed manifests refresh every four seconds and advertise a two-minute live window. A successful initial request alone does not establish continuous device playback.
- Found missing MediaItem multi-session configuration required by Media3 for rotating keys; enabled it only for encrypted Mediaset sources. This is a compatibility correction, not proof that key rotation caused the reported failure.
- Added the documented recovery for ERROR_CODE_BEHIND_LIVE_WINDOW. No unrestricted retry of DRM, authorization or other playback errors was introduced.
- Added four regression cases for protected Mediaset configuration, unprotected TGcom24 behavior, unchanged DRM settings for other providers and rejection of HTTP license URLs.
- References: https://developer.android.com/media/media3/exoplayer/drm and https://developer.android.com/media/media3/exoplayer/live-streaming .
- Four sampled manifest refreshes per channel (Canale 5, Italia 1, Rete 4 and TGcom24), spanning about three minutes, all returned current manifests and HTTP 206 audio-segment samples (16 successful segment requests). Key identifiers did not change during these observations; DRM rotation was not reproduced.
- GitHub Actions run 45248881329, build job 137952863318: Java formatting, all unit tests (49 cases in the source suite), release/debug builds and lint passed. Lint: zero errors, eight existing warnings. The separate emulator UI job was still running when the APK was prepared.
- APK: ListenTv-1.4.1.apk, versionCode 14, 6,442,612 bytes; SHA-256 ae3c5433a537895776300253a3a100738ddc8eda39590cdc639cd84af8bc037b.
- v1/v2/v3 signatures verified; certificate SHA-256 8f473cc34b872ae99d4e630ded22ec544a0c6440981c8774318908e8ab887795 matches the established release key.
- Hardware Widevine/Android Auto verification and confirmation of the reported playback fix remain outstanding.


## 1.5.0 — 2026-12-27

- All 51 built-in official resolver inputs checked from the local network: 49 valid manifests/HLS media playlists, K2 and Frisbee HTTP 504 for both official HLS/DASH variants. See CHANNEL_STATUS.md. No DRM audio was decrypted by this probe.
- Active/resolving phone controller bindings survive Activity.onStop (screen-off); UI listeners/timers detach there. Activity.onDestroy always releases the controller. Paused/idle activity bindings release on stop.
- MediaLibraryService, mediaPlayback foreground-service type, WAKE_LOCK and network wake mode remain in place. Task removal during rebuffering now keeps ongoing playback instead of treating isPlaying=false as a stop.
- Added user-initiated Android battery-optimization exemption with REQUEST_IGNORE_BATTERY_OPTIMIZATIONS, current restriction status, one-time offer and menu access. App details provide access to manufacturer-specific restrictions. No user setting is changed without Android confirmation.
- Added an instrumentation test against the production service. It plays a looping, generated silent WAV via a custom HTTPS source, disconnects its observer controller, sends Home/screen-off, waits 30 seconds, checks the foreground service and advancing position, finishes the activity and checks continued playback before Pause/cleanup. It does not test broadcaster DRM or a manufacturer's power manager. The fixture exists only in androidTest sources.
- Added five regression cases for buffering/pause lifecycle decisions and Discovery fallback, protected-stream rejection and invalid manifests.
- GitHub Actions run 52110364558: build job 161131714891 and UI/device-test job 161132841002 both passed. Java formatting, the 54-case unit suite, release/debug/instrumentation APK compilation and lint completed successfully.
- The Android 35 emulator instrumentation returned OK (1 test). Assertions covered 30 seconds with PowerManager.isInteractive=false, an active foreground PlaybackService, an advancing audio position, playback after Activity.finish/controller disconnect and Pause. This is a generated silent fixture test, not a physical phone/OEM battery-management test.
- Phone/tablet UI and real programme-guide assertions also passed, with 51 channels displayed.
- Lint: zero errors and eleven warnings (eight pre-existing; two newer test-library versions; BatteryLife for the explicit battery-exemption request). The direct exemption flow is user-initiated for the reported background-interruption issue; Play Store policy should be reviewed before any Play Store distribution.
- Signed APK: ListenTv-1.5.0.apk, versionCode 15, 6,446,708 bytes; SHA-256 f7ff0c1d76cea3f2d1343814f61eafa397cb52161b8b6a6085178be6001d5e62.
- APK signatures v1/v2/v3 verified. Certificate SHA-256 8f473cc34b872ae99d4e630ded22ec544a0c6440981c8774318908e8ab887795 matches prior stable releases. The silent androidTest asset is absent from the release APK.
- No physical Android Auto, manufacturer-specific battery restrictions or long-running Widevine playback was tested. K2/Frisbee remain unavailable upstream.
