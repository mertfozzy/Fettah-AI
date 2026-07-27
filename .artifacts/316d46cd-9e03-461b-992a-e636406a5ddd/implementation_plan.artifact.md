# Functional Enhancements & Navigation Update

This plan outlines the steps to fully implement the Quran and Duas content, activate social sharing features, and replace the Profile tab with a functional AI Chat interface. All content will be unified in English as requested.

## User Review Required

> [!IMPORTANT]
> - **Language Unification**: Following the "English for now" policy, I will provide English translations and pronunciations for all religious content (Quran and Duas).
> - **AI Chat Tab**: The "Profile" tab will be permanently removed and replaced with the "AI Chat" tab.
> - **Data Storage**: I will implement the Surah and Dua lists as local data objects within the screen files or a dedicated data file for efficiency.

## Proposed Changes

### 1. Navigation Restructuring
Replace Profile with Chat.

#### [MODIFY] [Screen.kt](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/java/com/mertologue/fettahai/navigation/Screen.kt)
- Replace `Profile` object with `Chat`.
- Use `Icons.Default.AutoAwesome` (Sparkles) for the chat tab.

#### [MODIFY] [MainActivity.kt](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/java/com/mertologue/fettahai/MainActivity.kt)
- Update the `screens` list to include `Screen.Chat` instead of `Screen.Profile`.

#### [MODIFY] [AppNavigation.kt](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/java/com/mertologue/fettahai/navigation/AppNavigation.kt)
- Add route for `ChatScreen`.
- Remove `Profile` route.

### 2. Quran Tab Expansion (`QuranScreen.kt`)
- Implement a detailed `Surah` model with Arabic text and English translation.
- Add a clickable list of popular Surahs (Fatiha, Yasin, Ayatul Kursi, etc.).
- Implement a `ModalBottomSheet` or `Dialog` to show the full Surah content.

### 3. Qibla/Tools Tab Sharing (`ToolsScreen.kt`)
- Implement `shareMessage` function using `Intent.ACTION_SEND`.
- Hook the share icon in `FridayMessagesSection` to this function.

### 4. Duas Tab Transformation (`DuasScreen.kt`)
- Implement categorized `Dua` models (Daily, Healing, Prayer).
- Create a detail dialog displaying Arabic, English pronunciation, and English meaning.
- Add "Copy" and "Share" actions to the dialog.

### 5. New AI Chat Tab (`ChatScreen.kt`)
- **Emotion Chips**: Horizontal row with chips like "Anxious", "Happy", "Need Prayer", etc.
- **Message UI**: Differentiated bubbles for User (Emerald) and AI (Ivory).
- **Logic**: A simple `ViewModel` with a `MutableStateList` and a coroutine delay for mock responses.

## Verification Plan

### Automated Tests
- **Build**: Ensure the project compiles after removing Profile dependencies.
- **Navigation**: Verify all 5 tabs load correctly.

### Manual Verification
- **Sharing**: Test the share button to ensure the Android system chooser appears.
- **Interaction**: Verify that clicking Surahs and Duas opens the correct detail view.
- **Chat**: Verify emotion chips populate the input and mock responses trigger after a delay.
