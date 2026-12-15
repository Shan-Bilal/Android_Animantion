# Android Animation Demo

A small native Android project demonstrating fade and slide transitions with Java's Android view APIs. The original project used fixed pixel positions; the demo now scales the movement with screen density and remembers the selected greeting when the activity is recreated. No network connection or sign-in is required.

## Run locally

Open the repository in Android Studio with JDK 17 and Android SDK Platform 35. Select the `app` configuration and launch it on an emulator or device. This is a debug portfolio demo, not a Play Store release.

1. Tap **Replay entrance** to play the slide-and-fade animation.
2. Tap **Change greeting** to switch labels with a fade.
3. Rotate the device and check whether the selected greeting remains.

On Windows, run from the project root:

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest :app:assembleDebugAndroidTest
```

On Linux or macOS, use `./gradlew`. With a device or emulator connected, run `:app:connectedDebugAndroidTest` as a Gradle task to check the greeting flow and activity recreation.
