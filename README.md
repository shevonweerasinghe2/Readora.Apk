# READORA (`readora-android`)

Android Super App for personal book libraries, reading schedules, smart alarms, focus/Pomodoro timers, reading journals, quotes, analytics, streaks, achievements, Sinhala/English localization, and backup/restore.

## Automated APK Builds (GitHub Actions)

1. Push to `main` or open **Actions → Android CI Build → Run workflow**.
2. Download the `readora-debug-apk` artifact from the completed run.
3. Optional signed release APKs use GitHub Secrets:
   - `ANDROID_KEYSTORE_BASE64`
   - `ANDROID_KEYSTORE_PASSWORD`
   - `ANDROID_KEY_ALIAS`
   - `ANDROID_KEY_PASSWORD`

