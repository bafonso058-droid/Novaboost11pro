# NovaBoost — Huawei Nova 11 Pro / EMUI 14

This is a starter Android Studio project for a no-root, no-Shizuku utility.

## Important Android limitation
A regular third-party APK cannot silently disable or restore other apps, force-stop arbitrary apps, clear their private caches, or change protected system settings. Those operations require privileged access, device-owner management, root, or an approved user flow. NovaBoost therefore opens the relevant Android/EMUI settings screens and leaves every change under the phone owner's control.

The Restore guide explains how to reverse manual changes. Uninstalling an app may erase its data; reinstalling it cannot guarantee data recovery.

## Build the APK
1. Install Android Studio on a computer.
2. Open this folder as an existing project.
3. Allow Android Studio to install the Android Gradle Plugin / SDK components it requests (compile SDK 35).
4. Choose **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
5. Find the debug APK at `app/build/outputs/apk/debug/app-debug.apk`.
6. Transfer it to the Huawei phone, allow installation from that source if prompted, and install.

## Safety
- No root, Shizuku, Accessibility Service, VPN, or broad package visibility permission is requested.
- No automatic debloating or background-killing is performed.
- Settings action availability and labels can vary by EMUI firmware.
