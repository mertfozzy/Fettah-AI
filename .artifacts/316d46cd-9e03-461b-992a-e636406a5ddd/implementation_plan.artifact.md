# Implementation Plan: App Refinement & Language Unification

This plan details the steps to fully refine the "Fettah" app by implementing the missing Quran and Duas screens, unifying the app language to English, and applying the new premium app icon.

## User Review Required

> [!IMPORTANT]
> - **Language Unification**: All UI strings, including daily verses, hadiths, and duas, will be translated to English. Turkish support will be added in a future update as requested.
> - **App Icon**: The icon will be updated using the latest design provided by the user. I will handle the adaptive icon configuration (foreground + background).
> - **Quran & Duas Screens**: These will be implemented as functional lists to provide immediate value.

## Proposed Changes

### 1. App Icon Update
#### [NEW] [ic_launcher_foreground.png](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/res/drawable/ic_launcher_foreground.png)
- Use the provided image from Downloads.

#### [MODIFY] [ic_launcher_background.xml](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/res/drawable/ic_launcher_background.xml)
- Set to `#F5F2EC` to match the new design palette.

### 2. Language Unification (English Only)
#### [MODIFY] [DailyContentRepository.kt](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/java/com/mertologue/fettahai/data/repository/DailyContentRepository.kt)
- Translate verses, hadiths, and duas to English.

#### [MODIFY] [HomeViewModel.kt](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/java/com/mertologue/fettahai/ui/home/HomeViewModel.kt)
- Translate error messages.

#### [MODIFY] [ToolsViewModel.kt](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/java/com/mertologue/fettahai/tools/ToolsViewModel.kt)
- Translate quiz questions, mosque names, and progress labels.

#### [MODIFY] [HomeScreen.kt](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/java/com/mertologue/fettahai/ui/home/HomeScreen.kt) & [ToolsScreen.kt](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/java/com/mertologue/fettahai/tools/ToolsScreen.kt)
- Update all hardcoded Turkish UI strings to English.

### 3. New Screen Implementations
#### [NEW] [QuranScreen.kt](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/java/com/mertologue/fettahai/ui/quran/QuranScreen.kt)
- Simple list of Surahs with name, number of verses, and revelation type.

#### [NEW] [DuasScreen.kt](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/java/com/mertologue/fettahai/ui/duas/DuasScreen.kt)
- Categorized list of common Duas (Morning, Evening, Sleep, etc.).

#### [MODIFY] [AppNavigation.kt](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/java/com/mertologue/fettahai/navigation/AppNavigation.kt)
- Integrate the new `QuranScreen` and `DuasScreen` into the navigation graph.

## Verification Plan

### Automated Tests
- **Build**: Run a full Gradle build.

### Manual Verification
- **UI Audit**: Check all screens to ensure no Turkish strings remain.
- **Navigation**: Verify `Quran` and `Duas` tabs show the new content.
- **Icon Check**: Verify the new icon appears correctly on the device.
