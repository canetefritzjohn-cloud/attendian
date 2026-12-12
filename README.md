# Attendians – Smart Attendance Monitoring System

Attendians is a modern, professional Android application built with Jetpack Compose designed for schools, colleges, and universities to seamlessly manage student attendance, track real-time reports, and empower both teachers and students.

---

## 🔥 Steps to Connect & Run with Firebase

Attendians comes with built-in Firebase support (Authentication & Firestore) and an automatic offline fallback mode. Follow these steps to fully connect the app to your Firebase project:

### Step 1: Create a Firebase Project
1. Go to the [Firebase Console](https://console.firebase.google.com/).
2. Click **Add project** and follow the setup wizard (you can enable or disable Google Analytics).

### Step 2: Register your Android App in Firebase
1. In your Firebase project overview, click on the **Android icon** to add an Android app.
2. Enter your Android package name: `com.example.attendians` (this matches `applicationId` in `app/build.gradle.kts`).
3. (Optional) Provide an app nickname and debug signing certificate SHA-1 if you plan to use Google Sign-In or phone auth later.
4. Click **Register app**.

### Step 3: Download `google-services.json`
1. Download the `google-services.json` configuration file from the Firebase console setup wizard.
2. Place the downloaded `google-services.json` file inside the `app/` directory of your project:
   `app/google-services.json`

### Step 4: Enable Firebase Services in Console
1. **Authentication**:
   - In the Firebase Console, go to **Build > Authentication**.
   - Click **Get started**.
   - Enable **Email/Password** provider under Sign-in method.
2. **Firestore Database**:
   - In the Firebase Console, go to **Build > Firestore Database**.
   - Click **Create database**.
   - Choose a location and start in **Test mode** (or production mode with appropriate security rules).
   - Create a collection named `attendance` to store student attendance records.

### Step 5: Add Google Services Gradle Plugin (Optional for full build sync)
If you want the Google Services plugin to automatically parse `google-services.json`, add the Google Services classpath / plugin to your project-level and app-level build files:

In root `build.gradle.kts`:
```kotlin
plugins {
    id("com.google.gms.google-services") version "4.4.2" apply false
}
```

In `app/build.gradle.kts`:
```kotlin
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    id("com.google.gms.google-services")
}
```

### Step 6: Build & Run
1. Sync your project with Gradle files in Android Studio.
2. Run the app on an Android emulator or physical device.
3. Use the Teacher or Student portals to login, mark attendance, and sync records in real-time with Firebase Firestore!
