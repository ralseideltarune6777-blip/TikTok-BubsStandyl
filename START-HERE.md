# TikTok Bubs — start here from an iPhone

This folder is a complete Android project. You do not need Android Studio or a PC to submit the first cloud build.

## What is included

- `app/build.gradle.kts` with the Android application plugin applied correctly.
- `settings.gradle.kts` with `include(":app")`.
- Gradle 8.9 wrapper files: `gradlew`, `gradlew.bat`, and `gradle/wrapper/`.
- Quest/Horizon OS manifest settings for Quest 3S and other supported Meta devices.
- Initial purple/pink liquid-glass UI in `MainActivity.java`.
- GitHub Actions workflow at `.github/workflows/build.yml`.
- `README.md` with implementation and limitation notes.

## If you are using the existing repository

1. On your iPhone, open the existing `TT-BubblesStandby` repository in Safari.
2. Tap **Code**, then **Download ZIP**.
3. Attach that ZIP to Manus. This lets the project be inspected instead of accidentally overwriting unknown files.
4. After the project is merged, download the completed source bundle from Manus.

## If you are starting fresh

1. Create or open the `TT-BubblesStandby` repository on GitHub.
2. Download the source ZIP supplied with this project.
3. In the repository, use **Add file → Upload files**.
4. Upload the project files from the ZIP. The `.github/workflows/build.yml` file is required; make sure hidden files are not omitted.
5. Commit the upload to `main` or `master`.

If GitHub's mobile upload screen will not preserve folders, use GitHub's **Create new file** option for the workflow and paste the workflow content from `.github/workflows/build.yml`, then upload the remaining source files. The folder paths must remain exactly as shown.

## Run the cloud build

1. Open the repository's **Actions** tab.
2. Choose **Build TikTok Bubs APK**.
3. If the workflow does not start automatically, choose **Run workflow**.
4. Open the completed run.
5. Scroll to **Artifacts**.
6. Download `tiktok-bubs-debug-apk`.
7. Open the ZIP in the iPhone Files app. It contains `app-debug.apk`.

The APK cannot be installed directly by iOS. It must be transferred to Quest through an Android/Quest sideloading method that you choose. The app is a debug APK and is not a Store release.

## Expected build result

The successful run should contain:

```text
app/build/outputs/apk/debug/app-debug.apk
```

The workflow uses Java 17, Android SDK 35, and Gradle 8.9. The Android application plugin is applied in the `app` module, so `:app:assembleDebug` is a valid task.

## Current scope

This first APK implements the panel UI, sample bubbles, dragging, hide/show, filter state, and basic scrolling. It does not yet authenticate to Twitch, Discord, or TikTok LIVE, and it does not claim to draw over every immersive Quest game. Those capabilities require separate platform authentication work and real Quest testing.
