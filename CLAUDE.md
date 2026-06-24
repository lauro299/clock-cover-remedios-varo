# KMP Template — Project Instructions

## Build and Execution Commands
- **Sync Project**: `./gradlew sync`
- **Build All**: `./gradlew assemble`
- **Run Android**: `./gradlew :androidapp:installDebug` (or use Android Studio Run Configuration)
- **Run Desktop**: `./gradlew :desktopApp:run`
- **Unit Tests**: `./gradlew test` (commonTest), `./gradlew :library:jvmTest` (Desktop/JVM tests)
- **Lint**: `./gradlew lint`

## Design System

This project uses **Material 3 Expressive** as its design system.
Before any UI work, load the full reference with `/m3-expressive`.

### Non-negotiable rules
- Always use `MaterialExpressiveTheme` — never plain `MaterialTheme`
- All new M3 Expressive APIs require `@OptIn(ExperimentalMaterial3ExpressiveApi::class)`
- Every screen must adapt to Compact / Medium / Expanded window size classes
- Canonical layout for multi-pane screens: `ListDetailPaneScaffold`, `SupportingPaneScaffold`, or `LazyVerticalGrid` (Feed)
- Adaptive navigation: use `NavigationSuiteScaffold` (`org.jetbrains.compose.material3:material3-adaptive-navigation-suite`) — it auto-adapts to `NavigationBar` (Compact) / `NavigationRail` (Medium) / `NavigationDrawer` (Expanded)
- Touch targets minimum 48×48dp (`minimumInteractiveComponentSize()`)
- WCAG contrast: 4.5:1 text, 3:1 UI components
- 80/20 rule: 80% standard M3, 20% expressive (key moments only)
- Start from user need — identify core user journey before choosing tactics

---

## Tech Stack

| Layer | Library | Version |
|-------|---------|---------|
| UI | Compose Multiplatform | 1.11.1 |
| Design | material3 | 1.10.0-alpha05 |
| Navigation | Navigation3 | 1.1.1 |
| DI | Koin | 4.2.2 |
| Language | Kotlin | 2.4.0 |
| AGP | Android Gradle Plugin | 9.2.1 |

**Platforms:** Android (`:androidapp`), JVM Desktop (`:desktopApp`), Shared Library (`:library`)

---

## Project Structure

```
.
├── androidapp/           # Android application entry point
├── desktopApp/           # JVM Desktop application entry point
└── library/              # Shared Multiplatform Library
    └── src/commonMain/kotlin/com/example/
        ├── application/  # AppKoinApplication, App.kt
        └── feature/
            ├── ui/       # Screens + ViewModels (HomeScreen, LandingScreen)
            ├── navigation/ # Navigation.kt — Navigation3 routes
            └── ...       # data, domain, utils
```

### Naming conventions
- Screens: `<Name>Screen.kt` with `@Preview`-annotated composable
- ViewModels: `<Name>ScreenViewModel.kt` annotated with `@KoinViewModel`
- State: `<Name>ScreenState` data class
- Routes: serializable `@Serializable` objects in `Navigation.kt`

---

## Architecture Patterns

### ViewModel + Explicit Backing Fields (Kotlin 2.0+)
Use the `field` keyword to simplify backing properties.
```kotlin
@KoinViewModel
class ExampleViewModel(dep: SomeDependency) : ViewModel() {
    // Single property with explicit backing field
    val state: StateFlow<ExampleScreenState>
        field = MutableStateFlow(ExampleScreenState())

    fun onAction(action: ExampleAction) {
        // Update state directly via the mutable field
        state.value = state.value.copy(...)
    }
}
```

### Screen composable (two overloads — state + ViewModel)
```kotlin
// Stateful (production)
@Composable
fun ExampleScreen(viewModel: ExampleViewModel = koinViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    ExampleScreen(state = state, onAction = viewModel::onAction)
}

// Stateless (testable + previewable)
@Composable
fun ExampleScreen(state: ExampleScreenState, onAction: (ExampleAction) -> Unit) {
    // UI here
}

@Preview @Composable
private fun ExampleScreenPreview() {
    MaterialExpressiveTheme {
        ExampleScreen(state = ExampleScreenState(), onAction = {})
    }
}
```

### Navigation3 route registration
```kotlin
// Routes — in AppRoutes.kt (sealed class : NavKey)
@Serializable sealed class AppRoutes : NavKey {
    @Serializable object Home : AppRoutes()
}

// SavedStateConfiguration — required for Navigation3 serialization
val config = SavedStateConfiguration {
    serializersModule = SerializersModule {
        polymorphic(NavKey::class) {
            subclass(AppRoutes.Home::class, AppRoutes.Home.serializer())
        }
    }
}

// NavDisplay — replaces NavHost; entry<> replaces scene<>
val backStack = rememberNavBackStack(configuration = config, AppRoutes.Home)
NavDisplay(
    backStack = backStack,
    entryProvider = entryProvider {
        entry<AppRoutes.Home> { HomeScreen() }
    },
)
```

---

## M3 Expressive — Key Moments in This Project

Apply expressive tactics to these moments (not uniformly everywhere):
1. **Primary action** (main CTA button or FAB) — `ButtonGroup`, `SplitButton`, or expressive FAB
2. **Loading states** — `LoadingIndicator` / `ContainedLoadingIndicator`
3. **Screen transitions** — `sharedBounds()` + shape morph
4. **Hero content** — `displayLarge` + `FontWeight.Black` + `primary` color
5. **Action toolbars** — `HorizontalFloatingToolbar` with `vibrantFloatingToolbarColors()`

---

## Development Skills

When performing specific tasks, prioritize using these specialized skills for expert guidance:
- **Android CLI**: Use `android-cli` for project management, deployment, and environment diagnostics.
- **Navigation**: Use `navigation-3` for implementing deep links, backstacks, and advanced navigation patterns.
- **Compose UI**: Use `jetpack-compose-m3` for Material 3 components and design patterns.
- **Obfuscation & Optimization**: Use `r8-analyzer` to optimize build files and manage R8/ProGuard keep rules.
- **Testing**: Use `testing-setup` to configure unit tests, UI tests, and screenshot testing infrastructure.
