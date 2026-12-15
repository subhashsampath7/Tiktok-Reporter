# Blacka + Subhash — TikTok Report Assistant

A simple Android app for reviewing a TikTok profile and guiding a person through TikTok's official reporting flow.

## Safety and scope

This app does **not** automate, repeat, or bulk-submit reports. It does not attempt to cause an account ban. It validates a TikTok profile URL, opens the profile for human review, and leaves any genuine report submission to the user inside TikTok. A report does not guarantee that TikTok will take action.

## Build an APK on GitHub (no local Android setup required)

1. Create a new GitHub repository.
2. Upload the contents of this project to the repository's root (keep the `.github` folder).
3. Open the repository's **Actions** tab.
4. Select **Build Android APK** and click **Run workflow**, or push a commit to the `main` branch.
5. When the workflow completes, open the run and download the artifact named `BlackaSubhash-ReportAssistant-debug`.
6. Unzip the artifact to get `app-debug.apk`.

The APK is a debug build for testing. Android may ask you to allow installation from the browser or file manager. Only install APKs from sources you trust.

## Build locally (optional)

Requirements: JDK 17, Android SDK Platform 35, and Gradle 8.9.

```bash
gradle assembleDebug
```

APK output:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## App details

- App name: Report Assistant
- Package: `com.blacka.subhash.reportassistant`
- Minimum Android version: Android 6.0 (API 23)
- Branding: Blacka + Subhash
