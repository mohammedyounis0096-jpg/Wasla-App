# Velo Android App

Native Android shell for the Velo customer experience, powered by the CoreHR web platform.

- **App name:** Velo
- **Entry URL:** https://corehr.rawasem-sa.com/login.php
- **Package:** com.rawasem.corehrmobile (kept stable for upgrade compatibility)
- **Minimum Android:** Android 6.0 (API 23)

## Build locally

Requires JDK 17 and Gradle 8.9.

```bash
gradle assembleDebug
```

APK output: `app/build/outputs/apk/debug/app-debug.apk`.

## Automated APK

Every push to `main` triggers GitHub Actions. When the build succeeds, the workflow publishes or updates the **latest** GitHub Release with the APK.

The Android shell removes the in-app web loading bar, uses a black-and-white arrow launcher/splash mark, and enables WebAuthn/passkeys only when supported by the installed Android System WebView. Actual biometric sign-in remains tied to the website's account-bound authentication implementation and device/browser support.

## Notes

The app keeps HTTP/HTTPS navigation inside the WebView, preserves cookies for web sessions, supports downloads, and sends non-web URI schemes to Android apps. HTTPS certificate validation remains enabled.
