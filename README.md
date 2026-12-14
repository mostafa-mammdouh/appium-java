# Appium with Java

A native Android test for a fictional book catalog. An Appium screen object locates controls by accessibility ID. TestNG verifies that the demo book becomes visible after tapping **Browse books**.

## Requirements

- JDK 21, Maven, and PowerShell 7 for the included Android build script
- Android SDK Platform 35, Build Tools 35.0.0, and Platform Tools
- A running Android emulator or device listed as `device` by `adb devices`
- Appium 3 with the UiAutomator2 6.x driver

Set `ANDROID_HOME` to the SDK and make the platform tools available to the Appium process. Start Appium on loopback with `appium --address 127.0.0.1`.

## Run the test

From this directory, build the fictional app and run its test:

```powershell
pwsh -File ./demo-app/build.ps1
mvn test
```

The test installs `target/demo-catalog.apk` on the device. Set `APPIUM_UDID` if multiple devices are connected. `APPIUM_SERVER_URL` defaults to `http://127.0.0.1:4723`. The generated APK, temporary debug signing key, and Surefire reports are kept in `target`.
