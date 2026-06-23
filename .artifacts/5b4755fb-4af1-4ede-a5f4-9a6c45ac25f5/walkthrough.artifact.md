# Walkthrough - Fixing Deprecated `enableLanguageFeature`

I have updated the project configuration to use the modern `compilerOptions` DSL instead of the deprecated `enableLanguageFeature` call.

## Changes Made

### [Compose App Module]

#### [composeApp/build.gradle.kts](file:///mnt/projects/code/clock-cover-remedios-varo/composeApp/build.gradle.kts)
- Replaced the deprecated `sourceSets.all { languageSettings.enableLanguageFeature("ExplicitBackingFields") }` with the recommended `compilerOptions` block.
- Enabled the `ExplicitBackingFields` feature using the `-Xexplicit-backing-fields` compiler flag.

```diff
-    sourceSets.all {
-        languageSettings.enableLanguageFeature("ExplicitBackingFields")
-    }
+    compilerOptions {
+        freeCompilerArgs.add("-Xexplicit-backing-fields")
+    }
```

## Verification Results

### Automated Tests
- **Gradle Sync**: Successful. The deprecation warning for `enableLanguageFeature` is now resolved.
- **Build**: Executed `./gradlew :composeApp:assemble`, which completed successfully, confirming the new configuration is valid.
