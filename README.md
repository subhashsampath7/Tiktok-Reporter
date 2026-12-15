# Blacka + Subhash — Report Automation Lab v2.0

An Android learning project that demonstrates URL validation, START/STOP controls, progress updates, and a timed background-style simulation.

## Important safety boundary
This is a **local simulation only**. It does not log in to TikTok, access TikTok's reporting endpoints, submit reports, automate account actions, or attempt to get an account banned. The entered TikTok profile URL is only format-validated and shown in the local activity log. Five simulated events are generated locally.

## Build APK with GitHub Actions
1. Upload this project to a GitHub repository, preserving the `.github` folder.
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
- Branding: Blacka + Subhash
