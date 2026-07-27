# App-wide UI, Functional, and Localization Overhaul

Comprehensive update to improve the user experience, fix keyboard issues in the chat, standardize typography, and localize the entire app into Turkish.

## Proposed Changes

### 1. Keyboard & Input Handling (Chat)

#### [MODIFY] [ChatScreen.kt](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/java/com/mertologue/fettahai/ui/chat/ChatScreen.kt)
- Remove `navigationBarsPadding()` from the root `Column`.
- Keep `Modifier.imePadding()` on the root `Column`.
- Ensure the input bar sits cleanly on the keyboard without extra gaps.

### 2. Global UI & Typography Scaling

#### [MODIFY] [HomeScreen.kt](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/java/com/mertologue/fettahai/ui/home/HomeScreen.kt)
#### [MODIFY] [QuranScreen.kt](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/java/com/mertologue/fettahai/ui/quran/QuranScreen.kt)
#### [MODIFY] [ToolsScreen.kt](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/java/com/mertologue/fettahai/tools/ToolsScreen.kt)
#### [MODIFY] [DuasScreen.kt](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/java/com/mertologue/fettahai/ui/duas/DuasScreen.kt)
- Update headers to `18.sp` - `20.sp` (Bold).
- Update card titles to `14.sp` - `15.sp` (Medium).
- Update body text/verses to `13.sp` - `14.sp` (Regular).
- Standardize card internal paddings to `8.dp` - `12.dp`.

### 3. Dynamic User Greeting

#### [NEW] [PreferenceManager.kt](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/java/com/mertologue/fettahai/data/repository/PreferenceManager.kt)
Implement a DataStore-based preference manager to store the user's name.

#### [MODIFY] [HomeViewModel.kt](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/java/com/mertologue/fettahai/ui/home/HomeViewModel.kt)
Load the user name from `PreferenceManager`.

#### [MODIFY] [HomeScreen.kt](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/java/com/mertologue/fettahai/ui/home/HomeScreen.kt)
Update the header to display the dynamic greeting: "Selamün Aleyküm, [Ad]" or just "Selamün Aleyküm".

### 4. 100% Turkish Localization

#### [MODIFY] [Screen.kt](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/java/com/mertologue/fettahai/navigation/Screen.kt)
Translate bottom navigation titles.

#### [MODIFY] App-wide
Translate all hardcoded strings (Prayer times, card headers, button labels, etc.) into Turkish.

## Verification Plan

### Automated Tests
- Build the project (`app:assembleDebug`) to ensure no syntax errors.

### Manual Verification
- Deploy to a device.
- Verify `ChatScreen` keyboard behavior.
- Check font sizes and paddings on all screens.
- Verify the greeting on the Home screen.
- Confirm all text is in Turkish.
