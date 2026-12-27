# ListenTv 1.5.0 — background listening and channel checks

- Keep active/resolving playback connected when the activity stops for screen-off; release the UI connection when the activity is destroyed.
- Preserve the foreground media service when the task is removed during buffering.
- Add Background playback settings in English and Italian, with a one-time explanation and Android battery-exemption request initiated by the user.
- Keep CPU/network wake handling active through the existing player and retain notification/audio-focus controls.
- Check all 51 official channel inputs: 49 valid manifests/playlists; K2 and Frisbee return HTTP 504 for both official HLS and DASH alternatives.
- Validate Discovery manifests and fall back to the other supported official format when its preferred CDN fails.
- Add an Android device test for screen-off audio, foreground-service state, advancing playback position, activity destruction and Pause, using a silent test fixture excluded from the release APK.
- Preserve channel IDs, favorites, TV8's position before NOVE and the release signing identity.

Confirm Android's Allow background playback request if offered. Some manufacturers additionally require unrestricted battery/background activity in App settings. Device policies and force-stop cannot be overridden silently.

See CHANNEL_STATUS.md and VERIFICATION.md for validation scope and outstanding hardware limitations.
