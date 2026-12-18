# CoreHR Mobile

Android WebView application for the CoreHR platform.

- **App name:** CoreHR Mobile
- **Entry URL:** https://corehr.rawasem-sa.com/login.php
- **Package:** com.rawasem.corehrmobile
- **Minimum Android:** Android 6.0 (API 23)

## Build locally

Requires JDK 17 and Gradle 8.9.

```bash
gradle assembleDebug
```

APK output: `app/build/outputs/apk/debug/app-debug.apk`

## Automated APK

Every push to `main` triggers GitHub Actions. When the build succeeds, the workflow publishes or updates the **latest** GitHub Release with the APK.

## Notes

The app keeps HTTP/HTTPS navigation inside the WebView, preserves cookies for web sessions, supports downloads, and sends non-web URI schemes to Android apps. HTTPS certificate validation remains enabled.
