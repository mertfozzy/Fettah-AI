# Implementation Plan - Rich Home Dashboard for Fettah AI

Transform the `HomeScreen` into a feature-packed dashboard with live prayer times, countdowns, and various Islamic tools.

## Proposed Changes

### Data Layer (Networking & Models)

#### [NEW] [PrayerTimesModels.kt](file:///C:/fettahai/app/src/main/java/com/mertologue/fettahai/data/model/PrayerTimesModels.kt)
- Define data classes for the Aladhan API response: `PrayerResponse`, `Timings`, `DateInfo`, `HijriDate`.

#### [NEW] [AladhanApiService.kt](file:///C:/fettahai/app/src/main/java/com/mertologue/fettahai/data/api/AladhanApiService.kt)
- Define Retrofit interface with `getTimingsByCity`.

#### [NEW] [PrayerTimesRepository.kt](file:///C:/fettahai/app/src/main/java/com/mertologue/fettahai/data/repository/PrayerTimesRepository.kt)
- Implement repository to fetch and provide prayer time data.

### Business Logic

#### [NEW] [HomeViewModel.kt](file:///C:/fettahai/app/src/main/java/com/mertologue/fettahai/ui/home/HomeViewModel.kt)
- Fetch prayer times on init.
- Implement live countdown logic for the next prayer.
- Manage Zikirmatik counter state.
- Handle loading and error states for the UI.

### UI Components

#### [NEW] [HomeScreen.kt](file:///C:/fettahai/app/src/main/java/com/mertologue/fettahai/ui/home/HomeScreen.kt)
- Build the main dashboard using `LazyColumn`.
- Implement 10 distinct sections/cards:
    1. Header & Location Bar
    2. Next Prayer Countdown Banner
    3. Daily Prayer Times Horizontal Grid
    4. Günün Ayeti (Verse of the Day)
    5. Günün Duası / Hadisi
    6. Fettah AI Quick Entry Banner
    7. Esmaül Hüsna Carousel
    8. Hızlı Zikirmatik
    9. Kıble Yönü Quick Card
    10. Hicri Takvim & Upcoming Events

### Navigation Integration

#### [MODIFY] [AppNavigation.kt](file:///C:/fettahai/app/src/main/java/com/mertologue/fettahai/navigation/AppNavigation.kt)
- Replace Home placeholder with the new `HomeScreen`.

## Verification Plan

### Automated Tests
- `gradlew assembleDebug` to ensure all new components compile.

### Manual Verification
- Verify prayer times match Istanbul data.
- Ensure the countdown timer updates every second.
- Test Zikirmatik button increments the counter.
- Verify horizontal scrolling in Prayer Times and Esmaül Hüsna sections.
- Check error state handling by disabling internet.
