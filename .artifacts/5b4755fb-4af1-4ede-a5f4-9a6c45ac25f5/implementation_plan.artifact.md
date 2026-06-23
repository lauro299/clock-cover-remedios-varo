# Fix Deprecated `androidLibrary` in `composeApp`

The `androidLibrary` block within the `kotlin` extension is deprecated in modern versions of the `com.android.kotlin.multiplatform.library` plugin (specifically since AGP 8.12.0/9.1.0). It should be replaced with the `android` block.

## Proposed Changes

### [Compose App Module]

#### [MODIFY] [composeApp/build.gradle.kts](file:///mnt/projects/code/clock-cover-remedios-varo/composeApp/build.gradle.kts)
- Rename the `androidLibrary` block to `android`.
- Clean up the unused import `com.android.build.api.dsl.CommonExtension`.

```diff
-    androidLibrary {
+    android {
         namespace = "org.example.common.library"
         // ...
     }
```

## Verification Plan

### Automated Tests
- Run Gradle sync to verify the deprecation warning is gone.
- Run `./gradlew :composeApp:assemble` to ensure the project still compiles.

### Manual Verification
- None required beyond build verification.
