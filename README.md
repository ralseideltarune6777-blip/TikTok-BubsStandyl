# TikTok Bubs — Quest 3S standalone Android panel

This repository is a native Android application foundation for Meta Quest / Horizon OS. The current build is intentionally dependency-light: it uses the Android application plugin and a custom Java `View`, so the first APK does not require Compose or third-party UI libraries.

## Exact Gradle diagnosis

The error `Cannot locate tasks that match ':app:assembleDebug' as task 'assembleDebug' not found in project ':app'` means the `:app` project was not exposing Android application tasks. The required fix is to apply the Android application plugin inside `app/build.gradle.kts`:

```kotlin
plugins {
    id("com.android.application")
}
```

This project also includes a root `build.gradle.kts` that declares the Android Gradle Plugin, a matching `settings.gradle.kts` with `include(":app")`, and a Gradle 8.9 wrapper. With those files present, `:app:assembleDebug` is a real task.

## Build from an iPhone using GitHub Actions

Push this project to the `TT-BubblesStandby` repository, or upload the ZIP contents through GitHub's mobile website. The workflow at `.github/workflows/build.yml` runs on GitHub's x86 Ubuntu runner, installs Android SDK 35, runs `./gradlew :app:assembleDebug`, and uploads `app-debug.apk` as the `tiktok-bubs-debug-apk` artifact.

On iPhone Safari:

1. Open the repository on GitHub and choose **Add file → Upload files**.
2. Upload the project contents, including `.github/workflows/build.yml` and the Gradle wrapper files.
3. Commit to `main` (or `master`).
4. Open the **Actions** tab and select **Build TikTok Bubs APK**.
5. After the run succeeds, open the run, scroll to **Artifacts**, and download `tiktok-bubs-debug-apk`.
6. Unzip it in the iPhone Files app. Install the APK on Quest using a supported Android/Quest sideload method; the APK itself is not installable directly by iOS.

## Quest implementation boundary

Meta's official Android guidance documents Horizon OS 2D panels, resizable windows, controller rays delivering standard Android touch/motion events, and the Meta VR Layout SDK for additional spatial windows. It does **not** document a general third-party API for drawing over arbitrary immersive games. Therefore this app is implemented as a non-immersive Horizon OS panel. It must not be described as a universal cross-game overlay until Meta documents and a headset test verifies that behavior.

The manifest declares Quest 2, Quest Pro, Quest 3, Quest 3S, and VR glasses support plus a 1024×640 default panel and 360×225 minimum panel. The broad device declaration is a compatibility target, not a test result for every device.

## Implemented in this iteration

- Native Android application module and debug build workflow.
- Purple/pink liquid-glass visual treatment.
- Sample chat bubbles and source labels for Twitch, Discord, and TikTok LIVE.
- Dragging the panel header with controller/hand-generated standard touch events.
- Dragging the floating bubble.
- Hide/show control.
- Filter toggle state.
- Simple swipe scrolling through sample messages.
- Connection rows that clearly report `NOT CONNECTED` or `AUDIO ONLY` rather than pretending to authenticate.
- TikFinity Mobile status row and an explanatory audio-only message.

## Not implemented or not verified

- Twitch OAuth and live chat WebSocket integration.
- Discord OAuth, gateway connection, or bot integration.
- TikTok LIVE text-comment integration. TikFinity Mobile documents audio alerts and TTS, but not an outbound text-event API. TikFinity Desktop DAPI requires a desktop app on the same computer, so text bubbles remain disabled without that relay.
- Cross-game drawing over arbitrary immersive apps.
- Universal controller grabbing outside the app's own Horizon OS panel. The current interaction relies on standard Android targeted input delivered to the panel.
- Quest hardware installation, Spatial Simulator verification, multi-window placement, or per-game compatibility testing. These require a Quest device or Meta's simulator.

## Official references

- [Meta: Create a new Android app](https://developers.meta.com/vr/documentation/android-apps/create-app/)
- [Meta: Android features overview](https://developers.meta.com/vr/documentation/android-apps/features-overview/)
- [Meta: Meta VR Layout SDK](https://developers.meta.com/vr/documentation/android-apps/meta-vr-layout-sdk/)
- [Meta: Horizon OS Android samples](https://github.com/meta-quest/horizon-android-samples)
