# Release Preparation Plan

Prepare the "Fettah" app for a crash-free release on Google Play by configuring R8/ProGuard, verifying permissions, and ensuring robust API key handling.

## Proposed Changes

### Configuration

#### [MODIFY] [rules.keep](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/keepRules/rules.keep)
Add necessary keep rules for:
- **Retrofit**: Keep interface methods and annotations.
- **Gson**: Keep data models used for serialization to prevent field obfuscation (which leads to null values after parsing).
- **OkHttp**: General OkHttp rules.
- **Compose**: Basic Compose keep rules (though mostly handled by default libraries now).

#### [MODIFY] [build.gradle.kts](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/build.gradle.kts)
- Enable R8/Minification for the `release` build type.
- Ensure `proguardFiles` are correctly linked.

### Security & Robustness

#### [MODIFY] [ChatRepository.kt](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/java/com/mertologue/fettahai/data/repository/ChatRepository.kt)
Add a check for `GROQ_API_KEY`. If it's missing or blank, throw a more descriptive exception or return a safe error state to avoid 401 crashes if the user forgot to configure it.

### Manifest Verification

#### [MODIFY] [AndroidManifest.xml](file:///C:/Users/street/AndroidStudioProjects/Fettah-AI/app/src/main/AndroidManifest.xml)
- Double-check permissions.
- Ensure `android:extractNativeLibs="false"` or similar optimizations if needed (optional but good).
- Verify `tools:replace` if there are manifest conflicts.

## Verification Plan

### Automated Tests
- Run `app:assembleRelease` to verify that the build succeeds with R8 enabled.

### Manual Verification
- I'll check the generated APK's classes (if possible in this environment) or just ensure the configuration follows best practices for the used libraries.
- Verify `BuildConfig` values are present in the build log/environment.
