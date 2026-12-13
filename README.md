# Utility Hub — Password Vault (Практична робота №2)

Android Java application with a local password vault. PIN setup stores only a salted KDF hash. Vault passwords are encrypted with AES/GCM using a key generated in Android Keystore. Optional strong biometric authentication uses AndroidX BiometricPrompt. Data is stored offline in app-private SharedPreferences as JSON. No INTERNET permission is requested.

## Requirements
- Android Studio with Android SDK 36 and JDK 11+
- Android device/emulator API 24+

## Run
Open this folder in Android Studio and run the `app` configuration. First launch asks for a 4–8 digit PIN or configured device biometrics. Add only synthetic demo credentials.

## Structure
`app/src/main/java/com/example/utilityhub/` contains activities, vault security and storage classes. Android manifest has biometric permissions and no network permission.
