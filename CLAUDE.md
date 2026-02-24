# KMP Template — Project Instructions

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
| UI | Compose Multiplatform | 1.10.0 |
| Design | material3 | 1.10.0-alpha05 |
| Navigation | Navigation3 | 1.0.0-alpha06 |
| DI | Koin | 4.2.0-RC1 |
| Language | Kotlin | 2.3.0 |

**Platforms:** Android, iOS, JVM Desktop (JS/WASM disabled)

---

## Project Structure

```
composeApp/src/commonMain/kotlin/com/example/
├── application/          # AppKoinApplication, App.kt, platform expect/actual
└── feature/
    ├── ui/               # Screens + ViewModels (HomeScreen, DetailScreen, LandingScreen)
    ├── navigation/       # Navigation.kt — Navigation3 routes
    ├── data/             # (empty — ready for data layer)
    ├── domain/           # (empty — ready for domain layer)
    └── utils/            # (empty)
```

### Naming conventions
- Screens: `<Name>Screen.kt` with `@Preview`-annotated composable
- ViewModels: `<Name>ScreenViewModel.kt` annotated with `@KoinViewModel`
- State: `<Name>ScreenState` data class
- Routes: serializable `@Serializable` objects in `Navigation.kt`

---

## Architecture Patterns

### ViewModel + StateFlow
```kotlin
@KoinViewModel
class ExampleViewModel(dep: SomeDependency) : ViewModel() {
    private val _state = MutableStateFlow(ExampleScreenState())
    val state: StateFlow<ExampleScreenState> = _state.asStateFlow()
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
    onBack = { backStack.removeLastOrNull() },
    entryProvider = entryProvider {
        entry<AppRoutes.Home> { HomeScreen() }
    },
)
```

### DI module registration
```kotlin
// In FeatureModule.kt
val featureModule = module {
    viewModelOf(::ExampleViewModel)
    // or: single { ExampleRepository() }
}
```

---

## M3 Expressive — Key Moments in This Project

Apply expressive tactics to these moments (not uniformly everywhere):
1. **Primary action** (main CTA button or FAB) — `ButtonGroup`, `SplitButton`, or expressive FAB
2. **Loading states** — `LoadingIndicator` / `ContainedLoadingIndicator` (not `CircularProgressIndicator` for < 5s)
3. **Screen transitions** — `sharedBounds()` + shape morph
4. **Hero content** — `displayLarge` + `FontWeight.Black` + `primary` color
5. **Action toolbars** — `HorizontalFloatingToolbar` with `vibrantFloatingToolbarColors()`

For detailed API reference, examples, and guidelines → `/m3-expressive`