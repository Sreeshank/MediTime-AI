# MediTime AI

**An offline Android app that helps families keep medicine reminders in sync with printed prescriptions.** Built for [Slay Hacks](https://slayy-hacks.devpost.com/) · Android 8.0+ · Kotlin · Jetpack Compose

A reminder is set for 8 AM. The saved plan says **10 mg**, but a new prescription says **20 mg**. What should change before the phone rings? MediTime AI puts the two records side by side, lets you check the original text, and waits for confirmation before updating the schedule.

[![Watch MediTime AI on YouTube. The app compares a saved strength of 10 mg with a proposed 20 mg.](docs/images/meditime-demo.jpg)](https://youtu.be/qmORgj68BlY)

[![Try live demo in your browser](https://img.shields.io/badge/Try_live_demo-Appetize-00796B?style=for-the-badge&logo=android&logoColor=white)](https://appetize.io/app/b_q4lqi4v5tjes4bd24antl4rtbe)

**[Watch the demo on YouTube](https://youtu.be/qmORgj68BlY)** · [Demo walkthrough](#try-the-demo) · [Build from source](#build-from-source) · [Test results](#test-results)

> [!IMPORTANT]
> This hackathon prototype uses fictional examples and has not been clinically validated. A scan can misread a label or miss an instruction. Check unclear changes with a pharmacist or prescriber. The app cannot determine whether a medicine is safe to take.

## From prescription to reminder

| Check the original | Compare the plans | Check the carton |
|:---:|:---:|:---:|
| [![Review the recognized prescription row and edit its fields](docs/images/demo-fields.png)](docs/images/demo-fields.png) | [![Compare the saved 10 mg strength with the proposed 20 mg](docs/images/demo-compare.png)](docs/images/demo-compare.png) | [![Carton check shows an expired date and a possible strength mismatch](docs/images/demo-mismatch.png)](docs/images/demo-mismatch.png) |

**Read a printed page.** Take a photo, import an image, or open the first page of a PDF. Select one medicine at a time. Check the strength, quantity, unit, frequency, times, and duration against the original.

**Decide what to save.** Review differences and confirm a replacement or defer it. A missing line never cancels an existing reminder. The scan workflow handles daily schedules. Use the medicine editor for specific weekdays.

**Follow the routine.** Switch between family profiles, review the week, log doses, snooze reminders, and check low stock. Insights highlights times when reminders often go unanswered. An unconfirmed alert does not establish that someone missed a dose.

<details>
<summary>More screenshots · Setup, daily plan, scanner, medicines and Insights</summary>

| Start the family demo | Today | Scan a sample |
|:---:|:---:|:---:|
| ![Fictional family onboarding](docs/images/demo-welcome.png) | ![Daily schedule and next reminder](docs/images/demo-today.png) | ![Printed sample and recognized lines](docs/images/demo-scan.png) |

| Medicines | Insights |
|:---:|:---:|
| <img src="docs/images/demo-meds.png" alt="Active medicines and low-stock labels" width="270"> | <img src="docs/images/demo-insights.png" alt="Evening reminder patterns for one fictional profile" width="270"> |

</details>

## Try the demo

**[Launch MediTime AI in your browser](https://appetize.io/app/b_q4lqi4v5tjes4bd24antl4rtbe)** and select **Tap to Start**. Appetize streams an Android device over the internet. No APK download or Appetize account is required. Use only the included fictional samples and keep the browser session online.

**To test offline**, install the [demo build](#build-from-source) on a dedicated Android device or emulator and turn on airplane mode. The app creates real alarms.

The video calls the fictional patient Olivia. The demo and screenshots use Lakshmi.

1. Choose **Start family demo**.
2. Open **Scan → Updated**. Select **Veluna** and compare the recognized row with the printed page. Leave the incomplete **Zomira** entry unresolved.
3. Check the proposed **10 mg → 20 mg** change. Select **Review replacement → Confirm**, then open **Medicines** to see the updated entry.
4. Open **Scan → Packaging → Package**. Choose the Veluna line and the saved Veluna entry. The old carton should trigger both a strength mismatch and an expiry warning.
5. Open **Insights** to explore the sample history. To test a notification without logging a dose, go to **More → Settings → Alarm diagnostics**.

[Timed walkthrough](DEMO_SCRIPT.md) · [Complete feature list](FEATURES.md) · [Known limitations](KNOWN_LIMITATIONS.md)

## How it works offline

The Android app processes documents and reminder history on the device. It requires no cloud account, API key, or internet permission.

| Component | What it does |
|---|---|
| CameraX and bundled Google ML Kit | Capture images and recognize printed text locally. The demo focuses on printed English. |
| Kotlin parsing and comparison rules | Extract editable fields, compare saved values, and flag discrepancies. These rules cannot verify drug identity or authenticity. |
| Room, DataStore and AlarmManager | Store records and preferences locally, then schedule Android reminders after confirmation. |
| On-device logistic regression | Learn patterns from one profile’s reminder history, including time of day and weekday versus weekend. The model cannot change a schedule. |
| Jetpack Compose, Material 3 and Hilt | Render the interface and connect screens to application services. |

[Architecture](ARCHITECTURE.md) · [AI implementation](AI_IMPLEMENTATION.md) · [Model card](MODEL_CARD.md) · [Safety boundaries](AI_SAFETY.md)

## Build from source

Open the repository root in Android Studio. Install Android SDK Platform 35 and Build Tools 34.0.0, then select JDK 17 or 21. The first Gradle build needs internet access to download dependencies.

Run **one** of the following from the repository root with a test device connected. On macOS or Linux, use `./gradlew` in place of `.\gradlew.bat`.

| Edition | Windows PowerShell | Application ID |
|---|---|---|
| Demo with fictional records | `.\gradlew.bat -Pjudge=true installDebug` | `dev.meditime.ai.demo` |
| Standard | `.\gradlew.bat installDebug` | `dev.meditime.ai` |

Both editions can coexist on a device. To build an APK without installing, replace `installDebug` with `assembleDebug`. Both builds write to `app/build/outputs/apk/debug/app-debug.apk`, so copy the first APK before building the other edition.

## Test results

The recorded verification run used a Pixel 5 emulator running Android 11 in airplane mode for device tests.

| Check | Result |
|---|---|
| Standard build, host tests | 48 of 48 passed |
| Demo build, Android instrumentation | 14 of 14 passed |
| Android lint | 0 errors, 40 warnings |
| Field extraction on 30 synthetic scans | 177 correct, 6 incorrect, 22 missing out of 205 expected fields |

The extraction benchmark scored the first medicine row on each synthetic page. It does not measure performance on handwritten prescriptions or real clinical documents.

```powershell
# Local tests and lint
.\gradlew.bat testDebugUnitTest lintDebug

# Run on a dedicated emulator or test device with a fresh demo profile
.\gradlew.bat -Pjudge=true connectedDebugAndroidTest
```

[Verification record](TEST_RESULTS.md) · [Synthetic dataset](DATASET_CARD.md) · [Project contributions](CONTRIBUTIONS.md)
