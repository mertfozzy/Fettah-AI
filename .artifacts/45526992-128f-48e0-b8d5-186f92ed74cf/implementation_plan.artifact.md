# Implementation Plan - Gemini AI Chat Activation & Polish

Fully activate and polish the **Fettah AI Chat** experience with secure API key management, improved spiritual guidance logic, and a premium Glassmorphic UI.

## Proposed Changes

### Business Logic

#### [MODIFY] [ChatViewModel.kt](file:///C:/fettahai/app/src/main/java/com/mertologue/fettahai/chat/ChatViewModel.kt)
- **Secure Initialization**: Use `BuildConfig.GEMINI_API_KEY` for the `GenerativeModel`.
- **Turkish System Prompt**: Implement the detailed "Sen Fettah AI'sın" instructions to ensure compassionate, 3-step structured responses.
- **Robust Parsing**: Refine `parseResponse` to match the updated prompt markers (`AYET:`, `REFLECTION:`, `DUA:`).
- **Error Handling**: Implement specific handling for network issues and API quota limits with descriptive Turkish error messages.

### UI & UX Refinement

#### [MODIFY] [FettahAIChatScreen.kt](file:///C:/fettahai/app/src/main/java/com/mertologue/fettahai/chat/FettahAIChatScreen.kt)
- **Premium Bubbles**: Apply `BorderStroke(1.dp, Color(0xD4D4AF37))` and glassmorphic translucent backgrounds to AI message cards.
- **Quick Start UI**: Add a horizontal scroll bar with "Hızlı Başlangıç Soruları" (e.g., "Gelecek kaygısı yaşıyorum") visible only when the chat is empty.
- **Pulsing Loader**: Implement an animated pulsing loading indicator using `InfiniteTransition`.
- **Input Validation**: Disable the Send FAB when the input is blank or the AI is busy generating.
- **Visual Elevation**: Add a subtle gradient background to the chat container matching the Home screen.

## Verification Plan

### Automated Tests
- `gradlew assembleDebug` to ensure `BuildConfig` and dependencies are correctly configured.

### Manual Verification
- **Empty State**: Verify quick start questions appear and correctly trigger the chat when tapped.
- **AI Interaction**: Send a struggle (e.g., "Sınav stresim var") and verify the 3-step Turkish response structure.
- **Error Handling**: Simulate no internet and verify the user-friendly error card/toast.
- **Navigation**: Ensure the back button and bottom bar work correctly while in the chat.
