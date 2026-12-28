# Privacy Policy

PixelPlayerOSS is local-first and does not include analytics, advertising SDKs, Firebase, Crashlytics, or Google Play Services runtime dependencies.

## Data Stored On Device

The app stores music library metadata, playlists, favorites, lyrics, preferences, playback state, artwork cache, and optional backup/restore data on the device.

## Network Access

Core music-library scanning and playback use local Android MediaStore content and do not require an account or internet connection. Optional server, streaming, online-lyrics, online-artwork, MusicBrainz lookup, and ListenBrainz scrobbling integrations are disabled in this offline-player build. The app may still contact the configured update service when the user opens the Updates screen or when automatic update checks are enabled; these requests contain standard request headers and app-version information, not the user's music library or playback history.

## Files And Media

PixelPlayerOSS requests media/file permissions to scan and play local music, read artwork, edit metadata, and export/import user backups. Optional Navidrome/Subsonic and Jellyfin downloads are stored in the app's private files area for offline playback and are excluded from Android cloud backup and device transfer.

## Crash Reports

The app keeps crash logs locally for troubleshooting. It does not automatically upload crash reports.

## Contact

Open a GitHub issue for privacy questions that do not contain sensitive personal data.
