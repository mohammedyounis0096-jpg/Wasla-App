# Velo Android
Fresh Android WebView shell for the Rawasem CoreHR portal.

- App label: Velo
- Package ID retained: com.rawasem.corehrmobile
- Portal: https://corehr.rawasem-sa.com/login.php
- Splash: black with white arrow mark
- No top progress indicator
- WebAuthn is enabled only when supported by Android System WebView.

Important: passkeys/biometrics require a correctly configured WebAuthn relying party on the server and end-to-end testing on supported Android devices. The Android wrapper alone cannot guarantee account-bound biometric authentication. The portal's bottom navigation height is controlled by the website CSS and must be adjusted in the portal source.
