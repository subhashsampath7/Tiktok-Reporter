# BLACKA – TikTok Report Assistant

Native Android starter project (Java). It accepts a TikTok URL, opens the profile, and guides the user to report manually through TikTok. It does not automate or mass-submit reports.

## Build the APK automatically online

1. Create a **Private** repository on GitHub. Set its name to `BlackaReportAssistant` (or any name you like).
2. Extract this ZIP on your phone or computer.
3. Upload the **contents** of the extracted project folder to the repository root. Keep the hidden `.github` folder and its `workflows/android-apk.yml` file. Do not upload an extra enclosing `BlackaReportAssistant` folder.
4. Make sure the repository's default branch is `main` (or `master`).
5. Every push/upload to `main` or `master` starts the cloud build automatically. You can also run it from **Actions → Build BLACKA APK → Run workflow**.
6. When the workflow finishes successfully, open the workflow run and download **BLACKA-debug-APK** under **Artifacts**.
7. Extract that downloaded ZIP. It contains `app-debug.apk`.

No Android Studio or local Android SDK is needed. GitHub Actions usage limits apply; the first build can take a few minutes.

Package: `com.blacka.reportassistant`
Minimum Android: 6.0 (API 23)
Developer branding: Blacka
