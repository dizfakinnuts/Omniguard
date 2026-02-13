# OmniGuard: Family & Career Co-Pilot

OmniGuard is a voice-first AI assistant Android app designed to act as an active guardian for busy users. It features task management, voice interaction, location tracking, and "anti-snooze" missions.

## Features implemented
- **MVVM Architecture** with Hilt Dependency Injection.
- **Jetpack Compose** UI (Material 3).
- **Room Database** for local task storage.
- **Voice Assistant**: Speech-to-Text (SpeechRecognizer) and Text-to-Speech (TTS).
- **Task Scheduling**: Exact alarms using `AlarmManager`.
- **Notifications**: Interactive task reminders.
- **Location**: Geofencing and location verification using `FusedLocationProvider`.
- **Camera Missions**: CameraX integration for scanning tasks (stubbed).

## Prerequisites
- Android Studio Iguana or later.
- JDK 17.
- Android SDK 34.

## Setup & Build
1.  **Clone/Open** the project in Android Studio.
2.  **Sync Gradle**: Ensure all dependencies are downloaded.
3.  **Firebase Setup**:
    - Create a project in the [Firebase Console](https://console.firebase.google.com/).
    - Add an Android app with package `com.omniguard`.
    - Download `google-services.json` and place it in the `app/` directory.
    - (Optional) Enable Realtime Database for sync features.
4.  **Google Maps API**:
    - If using Maps/Location limits, ensure you have a valid API Key in `local.properties` or Manifest (for production).
5.  **Run**:
    - Connect a device or start an emulator (API 33+ recommended).
    - Run the `app` configuration.

## Permissions
The app requests the following runtime permissions:
- Microphone (Voice Input)
- Camera (Missions)
- Location (Geofencing)
- Notifications (Reminders)
- Exact Alarms (Scheduling)

## Project Structure
- `com.omniguard.data`: Room entities, DAO, Repository.
- `com.omniguard.di`: Hilt modules.
- `com.omniguard.feature`: Feature-specific logic (Alarm, Camera, Location, Notification, Voice).
- `com.omniguard.ui`: Compose screens, viewmodels, theme.
