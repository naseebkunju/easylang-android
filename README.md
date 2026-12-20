# LinguaFloat AI – Android Starter Project

This is the first native Android starter for LinguaFloat AI. It is a foundation, not the complete product.

## Included in this starter
- Kotlin + Jetpack Compose home screen
- Permission flow for Android floating windows
- Basic floating overlay service (draggable mini panel)
- Android input method service registration (keyboard skeleton)
- GitHub Actions workflow to build a debug APK

## Not implemented yet
- Manglish-to-Malayalam transliteration
- Arabic full-Harakat diacritization and keyboard UI
- Translation / AI grammar APIs
- Voice recognition integration
- Sticker generation
- One-tap insertion from the floating panel into third-party apps

These will be developed and tested in later phases. The custom keyboard will use Android's supported InputMethodService/InputConnection APIs for text insertion. The overlay itself cannot directly type into every app's text field.

## Package
`com.linguafloat.ai`

## Build on GitHub Actions
1. Upload this project to a GitHub repository named `LinguaFloatAI`.
2. The workflow `.github/workflows/android.yml` runs on push.
3. Open the repository's **Actions** tab and select the latest workflow.
4. Download the `LinguaFloatAI-debug-apk` artifact after the workflow succeeds.

## Build locally (if Android Studio becomes available)
Open this folder as an Android project and run:
`gradle assembleDebug`

## Android permissions
The app asks the user to enable "Display over other apps" for the floating assistant. The keyboard must be enabled manually in Android Settings > General management > Keyboard list and default (menu wording varies by Samsung software version).

Never enter passwords or OTPs into third-party AI processing. The production keyboard must avoid collecting sensitive fields.
