# Blacka + Subhash — Official Report Assistant v3.2

An Android helper for preparing a factual TikTok report and making the official reporting flow quicker.

## Quick workflow
- Validates TikTok profile URLs (`tiktok.com/@username`, including `www` and `m` hosts).
- Lets the user choose a report reason and enter specific evidence.
- On **START**, prepares the report draft, copies it to the clipboard automatically, and opens the TikTok profile.
- The user opens TikTok's Report flow, chooses the appropriate reason, reviews/pastes the draft, and submits only if accurate.
- The user can optionally mark the report as submitted; the app asks for confirmation and records only a local status.
- STOP / CLEAR removes the current draft and resets the form.

## Important limitation
This app does **not** log in to TikTok, call private or undocumented endpoints, automatically press TikTok's Submit button, submit reports, automate repeated/bulk reports, or guarantee enforcement. The final submission must be reviewed and performed by the user in TikTok. The local submitted status is not verified by TikTok.

## Build APK with GitHub Actions
1. Upload the project to a GitHub repository, preserving the `.github` folder.
2. Open **Actions**.
3. Select **Build Android APK** and choose **Run workflow** (or push to `main`).
4. When successful, open the workflow run and download `BlackaSubhash-ReportAssistant-debug` under **Artifacts**.
5. Extract the ZIP to get `app-debug.apk`.

## Local build
Requirements: JDK 17, Android SDK Platform 35, Gradle 8.9.

```bash
gradle --no-daemon assembleDebug
```

APK output: `app/build/outputs/apk/debug/app-debug.apk`

## App details
- App label: Report Assistant
- Package: `com.blacka.subhash.reportassistant`
- Minimum Android: 6.0 (API 23)
