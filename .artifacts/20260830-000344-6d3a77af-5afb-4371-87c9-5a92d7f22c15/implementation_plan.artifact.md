# Implementation Plan - Easypaisa Traffic Interception

## Goal
Capture decrypted HTTPS traffic from the Easypaisa app (`pk.com.telenor.phoenix`) on an Android 14 (API 34) emulator for authorized security testing.

## Proposed Changes

### 1. Environment Cloaking (Phase 1)
The app is terminating due to early-stage detection. We will use a script that performs deep system property spoofing and method suppression.

#### [nuclear_bypass_v2.js](file:///C:/Users/midre/AndroidStudioProjects/MyApplication/nuclear_bypass_v2.js)
- Spoof `Build` and `SystemProperties` to match a production Pixel 6.
- Hook `java.io.File` and `android.app.ActivityManager` to hide root and debug indicators.
- **New Strategy:** Implement a "Class Discovery" hook that monitors all class loading to identify obfuscated RASP entry points.

### 2. System CA Injection (Phase 2)
Android 14 ignores User CAs. We will move the Burp certificate to the system store.

#### [setup_system_ca.ps1](file:///C:/Users/midre/AndroidStudioProjects/MyApplication/setup_system_ca.ps1)
- Remount `/system` as RW.
- Copy `cacert.der` to `/system/etc/security/cacerts/` with the correct hash-based filename.

### 3. Dynamic SSL Pinning Bypass (Phase 3)
Target the Conscrypt engine directly to intercept traffic at the lowest possible layer before encryption.

## Verification Plan
1. **Manual Check:** App launches without the "Debuggable phone identified" screen.
2. **Burp History:** `pk.com.telenor.phoenix` appears in the Host column.
3. **Decryption:** View plaintext JSON/XML in the Burp Inspector.
