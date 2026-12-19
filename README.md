# MediTime AI
From prescription to daily care, even without the internet.

Android 8+ prototype for SLAY HACKS. Use fictional data. The separate demo package creates actual Android reminders. Use a dedicated test device.

## Judge walkthrough
Install MediTime-AI-Demo.apk on a test device and choose **Start family demo**. Follow the Home prompt or tap **Scan** and choose **Updated**. Review the fictional Veluna row and compare the saved 10 mg with the proposed 20 mg before confirming. Leave incomplete rows unapproved.

Open **Scan → Packaging → Package**. Choose the Veluna line and the saved Veluna medicine separately. The old carton should trigger a strength mismatch and an expiry warning. Open **Insights** to explore the fictional history. See DEMO_SCRIPT.md for the timed walkthrough.

## Build
Open this directory in Android Studio, install platform 35 and Build Tools 34.0.0, and select a compatible Java 17 or 21 JDK. Dependency resolution requires a connection on first build. The installed app uses local processing.

Run gradlew.bat assembleDebug for dev.meditime.ai. Copy app/build/outputs/apk/debug/app-debug.apk before changing variants. Run gradlew.bat -Pjudge=true assembleDebug assembleDebugAndroidTest for dev.meditime.ai.demo and its tests. Run gradlew.bat testDebugUnitTest lintDebug for host checks. Use the demo flag for sample assets and a dedicated clean emulator for instrumented tests.

Read DEMO_SCRIPT.md, AI_SAFETY.md and TEST_RESULTS.md before demonstrating. Nothing is published automatically.
