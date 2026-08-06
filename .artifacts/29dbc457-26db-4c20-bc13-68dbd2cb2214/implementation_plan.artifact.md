# Implementation Plan: Navigation Drawer, Settings & Notifications

This plan outlines the integration of a side navigation drawer, a comprehensive settings screen, and a local notification system for prayer times.

## User Review Required

> [!IMPORTANT]
> I will be using `AlarmManager` for prayer notifications instead of `WorkManager` because `AlarmManager` provides the exact timing precision required for prayer times.
> I will also add the `androidx.compose.material3:material3-window-size-class` and `androidx.core:core-role` if needed, but primarily I'll focus on the UI and Notification logic.

## Proposed Changes

### Navigation & UI Structure

#### [MODIFY] [Screen.kt](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/java/com/mertologue/fettahai/navigation/Screen.kt)
- Add new routes: `Settings`, `ReligiousDays`, `KazaTracker`, `About`.
- Add icons for the new routes.

#### [MODIFY] [MainActivity.kt](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/java/com/mertologue/fettahai/MainActivity.kt)
- Wrap `Scaffold` content in `ModalNavigationDrawer`.
- Implement `DrawerContent` with navigation items.
- Update `MainScreen` to handle drawer state.

#### [MODIFY] [AppNavigation.kt](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/java/com/mertologue/fettahai/navigation/AppNavigation.kt)
- Register new composables for the added routes.

### Settings & Data Storage

#### [MODIFY] [PreferenceManager.kt](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/java/com/mertologue/fettahai/data/repository/PreferenceManager.kt)
- Add keys for:
    - `CITY`, `COUNTRY`, `AUTO_LOCATION` (Boolean).
    - `NOTIFICATIONS_ENABLED` (Master Switch).
    - Per-prayer switches: `IMS_NOTIF`, `SUN_NOTIF`, `DZU_NOTIF`, `ASR_NOTIF`, `MAG_NOTIF`, `ISH_NOTIF`.
    - `NOTIF_SOUND_TYPE` (Enum/String: Adhan, Short, Silent).
    - `CALCULATION_METHOD` (Int/Enum).
    - `DARK_MODE` (Boolean).
    - `KAZA_PRAYERS` & `KAZA_FASTS` (Int).

#### [NEW] [SettingsScreen.kt](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/java/com/mertologue/fettahai/ui/settings/SettingsScreen.kt)
- Create UI for managing location, notifications, and app preferences.

### Notifications Logic

#### [NEW] [PrayerNotificationManager.kt](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/java/com/mertologue/fettahai/notifications/PrayerNotificationManager.kt)
- Implement logic to schedule exact alarms using `AlarmManager`.
- Handle permission requests for exact alarms (Android 12+) and notifications (Android 13+).

#### [NEW] [PrayerNotificationReceiver.kt](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/java/com/mertologue/fettahai/notifications/PrayerNotificationReceiver.kt)
- `BroadcastReceiver` to show the notification when an alarm triggers.

### Additional Features

#### [NEW] [ReligiousDaysScreen.kt](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/java/com/mertologue/fettahai/ui/drawer/ReligiousDaysScreen.kt)
- List of upcoming Islamic holidays and special nights.

#### [NEW] [KazaTrackerScreen.kt](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/java/com/mertologue/fettahai/ui/drawer/KazaTrackerScreen.kt)
- Simple counters for missed prayers and fasts, persisted via `PreferenceManager`.

## Verification Plan

### Automated Tests
- Verify that `PreferenceManager` correctly saves and retrieves new settings.
- Check that `PrayerNotificationManager` calculates the correct delay for the next alarm.

### Manual Verification
- Open the drawer and navigate to each new screen.
- Change a setting (e.g., disable a prayer notification) and verify it's persisted.
- Manually trigger a notification (via a test button or by setting an alarm for 1 minute in the future) to verify the sound and content.
