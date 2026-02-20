---
name: m3-expressive
description: >
  Material 3 Expressive implementation guide for Kotlin Multiplatform + Compose Multiplatform.
  Use when designing or implementing M3/M3 Expressive UI in this KMP project: selecting components,
  applying themes (MaterialExpressiveTheme, MotionScheme), using new Expressive APIs
  (ButtonGroup, LoadingIndicator, FloatingToolbar, FABMenu, SplitButton, shape morphing),
  creating color schemes, typography, shapes, adaptive layouts, or reviewing M3 compliance.
  Covers the full M3 + M3 Expressive design system scoped to this project's stack
  (Compose 1.10, material3 1.10.0-alpha05, Navigation3, Koin, KMP).
---

# M3 Expressive — KMP/Compose Implementation Guide

Apply Material Design 3 Expressive to this Kotlin Multiplatform project.
All components are available via `androidx.compose.material3:material3:1.10.0-alpha05` in `commonMain`.

## Reference Files

Read these as needed — they contain full design system documentation:

| Reference | Path | When to Read |
|-----------|------|--------------|
| Foundations | `/home/lauro/Downloads/material-thinking/references/foundations.md` | Layout, accessibility, window size classes, canonical layouts, design tokens |
| Styles | `/home/lauro/Downloads/material-thinking/references/styles.md` | Color system, typography, elevation, shape scale, icons, motion |
| Components | `/home/lauro/Downloads/material-thinking/references/components.md` | All 38 M3 components: usage, guidelines, selection guide |
| M3 Expressive | `/home/lauro/Downloads/material-thinking/references/m3-expressive.md` | Expressive motion tactics, shape morphing, 80/20 rule, implementation guidelines |

---

## Project Context

```
Stack:
- Compose Multiplatform: 1.10.0
- material3: 1.10.0-alpha05  (includes ALL M3 Expressive APIs)
- Navigation3: 1.0.0-alpha05
- Koin: 4.2.0-RC1
- Kotlin: 2.3.0

Platforms: Android, iOS, JVM Desktop (JS/WASM disabled)

Key source paths:
- Theme:      composeApp/src/commonMain/kotlin/com/example/application/
- Screens:    composeApp/src/commonMain/kotlin/com/example/feature/ui/
- Navigation: composeApp/src/commonMain/kotlin/com/example/feature/navigation/
```

---

## Theme Setup

### MaterialExpressiveTheme (replaces MaterialTheme)

All M3 Expressive components and motion require `MaterialExpressiveTheme`.
All Expressive APIs require `@OptIn(ExperimentalMaterial3ExpressiveApi::class)`.

```kotlin
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) {
        expressiveDarkColorScheme()   // or darkColorScheme(primary = ...)
    } else {
        expressiveLightColorScheme()  // or lightColorScheme(primary = ...)
    }

    MaterialExpressiveTheme(
        colorScheme = colorScheme,
        motionScheme = MotionScheme.expressive(),  // default for expressive; also: MotionScheme.standard()
        shapes = Shapes(                            // optional — customize shape scale
            extraSmall = RoundedCornerShape(4.dp),
            small = RoundedCornerShape(8.dp),
            medium = RoundedCornerShape(12.dp),
            large = RoundedCornerShape(16.dp),
            extraLarge = RoundedCornerShape(28.dp),
        ),
        typography = Typography(),                  // optional custom typography
        content = content,
    )
}
```

**Override MotionScheme for a subtree:**
```kotlin
CompositionLocalProvider(LocalMotionScheme provides MotionScheme.standard()) {
    // standard motion here
}
```

---

## New M3 Expressive Components

All require `@OptIn(ExperimentalMaterial3ExpressiveApi::class)`.

---

### ButtonGroup

Container that lays out buttons horizontally with animated width expansion on press.

```kotlin
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ButtonGroupSample() {
    ButtonGroup(
        overflowIndicator = { menuState ->
            ButtonGroupDefaults.OverflowIndicator(menuState = menuState)
        },
        expandedRatio = ButtonGroupDefaults.ExpandedRatio, // 0f disables animation
        horizontalArrangement = ButtonGroupDefaults.HorizontalArrangement,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        // Use scope helpers — they wire animateWidth automatically:
        clickableItem(onClick = { }, label = "Cut")
        clickableItem(onClick = { }, label = "Copy")
        clickableItem(onClick = { }, label = "Paste")
    }
}
```

**ToggleButtonGroup (single-select):**
```kotlin
var selected by remember { mutableIntStateOf(0) }
ButtonGroup(overflowIndicator = { ButtonGroupDefaults.OverflowIndicator(it) }) {
    listOf("List", "Grid", "Map").forEachIndexed { i, label ->
        toggleableItem(
            checked = selected == i,
            onCheckedChange = { selected = i },
            label = label,
        )
    }
}
```

**Connected buttons (shared shape):**
```kotlin
Row {
    ToggleButton(
        checked = true, onCheckedChange = {},
        shapes = ButtonGroupDefaults.connectedLeadingButtonShapes(),
    ) { Text("A") }
    ToggleButton(
        checked = false, onCheckedChange = {},
        shapes = ButtonGroupDefaults.connectedMiddleButtonShapes(),
    ) { Text("B") }
    ToggleButton(
        checked = false, onCheckedChange = {},
        shapes = ButtonGroupDefaults.connectedTrailingButtonShapes(),
    ) { Text("C") }
}
```

---

### SplitButton / SplitButtonLayout

Dual-action button: leading = primary action, trailing = secondary/contextual action.

```kotlin
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun SplitButtonSample() {
    var expanded by remember { mutableStateOf(false) }

    SplitButtonLayout(
        leadingButton = {
            SplitButtonDefaults.LeadingButton(onClick = { /* primary */ }) {
                Text("Save")
            }
        },
        trailingButton = {
            SplitButtonDefaults.TrailingButton(
                checked = expanded,
                onCheckedChange = { expanded = it },
            ) {
                Icon(Icons.Default.ArrowDropDown, contentDescription = "More options")
            }
        },
    )
}
```

---

### LoadingIndicator / ContainedLoadingIndicator

Replaces indeterminate `CircularProgressIndicator` for loads under ~5 seconds.
Morphs through `RoundedPolygon` shapes while animating.

```kotlin
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun LoadingIndicatorSamples() {
    // Indeterminate (default shapes from LoadingIndicatorDefaults.PolygonList)
    LoadingIndicator()

    // Determinate
    var progress by remember { mutableFloatStateOf(0f) }
    val animatedProgress by animateFloatAsState(progress)
    LoadingIndicator(
        progress = { animatedProgress },
        modifier = Modifier,
        color = MaterialTheme.colorScheme.primary,
        polygons = LoadingIndicatorDefaults.DeterminateIndicatorPolygons,
    )

    // Contained variant (shapes inside a colored container)
    ContainedLoadingIndicator(
        modifier = Modifier,
        containerColor = MaterialTheme.colorScheme.primaryContainer,
        indicatorColor = MaterialTheme.colorScheme.onPrimaryContainer,
        containerShape = MaterialTheme.shapes.medium,
    )
}
```

**Usage guideline:** Use `LoadingIndicator` instead of `CircularProgressIndicator` when:
- Load time is expected to be < 5 seconds
- Used in pull-to-refresh
- Read `references/components.md` → Progress Indicators for full guidance

---

### HorizontalFloatingToolbar / VerticalFloatingToolbar

Expressive contextual toolbar floating above content; collapses/expands with scroll.

```kotlin
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun FloatingToolbarSample() {
    var expanded by rememberSaveable { mutableStateOf(true) }
    val scrollBehavior = FloatingToolbarDefaults.exitAlwaysScrollBehavior()

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        bottomBar = {
            HorizontalFloatingToolbar(
                expanded = expanded,
                floatingActionButton = {
                    FloatingToolbarDefaults.VibrantFloatingActionButton(
                        onClick = { expanded = !expanded },
                    ) {
                        Icon(Icons.Filled.Add, contentDescription = "Add")
                    }
                },
                colors = FloatingToolbarDefaults.vibrantFloatingToolbarColors(),
                scrollBehavior = scrollBehavior,
                floatingActionButtonPosition = FloatingToolbarHorizontalFabPosition.End,
                leadingContent = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Filled.Search, contentDescription = "Search")
                    }
                },
                content = {
                    IconButton(onClick = {}) { Icon(Icons.Filled.Edit, "Edit") }
                    IconButton(onClick = {}) { Icon(Icons.Filled.Share, "Share") }
                    IconButton(onClick = {}) { Icon(Icons.Filled.Delete, "Delete") }
                },
            )
        },
    ) { padding ->
        // Screen content
    }
}
```

**Colors:**
- `FloatingToolbarDefaults.standardFloatingToolbarColors()` — subtle, blends with surface
- `FloatingToolbarDefaults.vibrantFloatingToolbarColors()` — high contrast, expressive

**VerticalFloatingToolbar** — same API, renders in a Column instead of Row, typically placed at the screen edge.

---

### FloatingActionButtonMenu (FABMenu)

Replaces speed dial / stacked small FABs. Use with `ToggleFloatingActionButton`.

```kotlin
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun FabMenuSample() {
    var menuExpanded by rememberSaveable { mutableStateOf(false) }

    Box(contentAlignment = Alignment.BottomEnd) {
        FloatingActionButtonMenu(
            expanded = menuExpanded,
            button = {
                ToggleFloatingActionButton(
                    checked = menuExpanded,
                    onCheckedChange = { menuExpanded = it },
                    modifier = Modifier.animateFloatingActionButton(
                        visible = true,
                        alignment = Alignment.BottomEnd,
                    ),
                ) {
                    Icon(
                        imageVector = if (menuExpanded) Icons.Filled.Close else Icons.Filled.Add,
                        contentDescription = if (menuExpanded) "Close menu" else "Open menu",
                        modifier = Modifier.animateIcon({ menuExpanded }),
                    )
                }
            },
        ) {
            // FloatingActionButtonMenuScope items (staggered animation handled automatically)
            FloatingActionButtonMenuItem(
                onClick = { menuExpanded = false },
                icon = { Icon(Icons.Filled.Camera, "Camera") },
                text = { Text("Camera") },
            )
            FloatingActionButtonMenuItem(
                onClick = { menuExpanded = false },
                icon = { Icon(Icons.Filled.Photo, "Gallery") },
                text = { Text("Gallery") },
            )
        }
    }
}
```

---

## Shape System (M3 Expressive)

### MaterialShapes — 36 Predefined Shapes

All normalized `RoundedPolygon` objects, usable directly or in `Morph`.

```
Basic:   Circle, Square, Slanted, Oval, Pill, Triangle, Diamond, Pentagon
Organic: Arch, Fan, SemiCircle, ClamShell, Gem, Heart
Pattern: Sunny, VerySunny
Cookie:  Cookie4Sided, Cookie6Sided, Cookie7Sided, Cookie9Sided, Cookie12Sided
Clover:  Clover4Leaf, Clover8Leaf
Pixel:   PixelCircle, PixelTriangle
Dynamic: Arrow, Ghostish, Burst, SoftBurst, Boom, SoftBoom, Flower, Puffy, PuffyDiamond, Bun
```

### Shape Morphing

```kotlin
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ShapeMorphSample() {
    var selected by remember { mutableStateOf(false) }
    val morphProgress by animateFloatAsState(
        targetValue = if (selected) 1f else 0f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
    )

    val shape = remember {
        Morph(
            start = MaterialShapes.Circle,
            end = MaterialShapes.Cookie9Sided,
        )
    }

    Box(
        modifier = Modifier
            .size(64.dp)
            .clip(shape.toShape(morphProgress))   // MorphShape via toShape()
            .background(MaterialTheme.colorScheme.primary)
            .clickable { selected = !selected },
    )
}
```

**sharedBounds() with shape morphing (Navigation3 transitions):**
```kotlin
Modifier.sharedBounds(
    sharedContentState = rememberSharedContentState(key = "card-$id"),
    animatedVisibilityScope = animatedVisibilityScope,
    clipInOverlayDuringTransition = OverlayClip(
        Morph(MaterialShapes.Square, MaterialShapes.Circle).toShape(fraction)
    ),
)
```

---

## Motion System

```kotlin
// Access motion tokens from theme
val motionScheme = MaterialTheme.motionScheme

// Spatial specs (scale/rotation)
val spatialSpec: FiniteAnimationSpec<Float> = motionScheme.defaultSpatialSpec()

// Effects specs (fade, color)
val effectsSpec: FiniteAnimationSpec<Float> = motionScheme.defaultEffectsSpec()

// Slow effects (for longer transitions)
val slowEffectsSpec = motionScheme.slowEffectsSpec()
```

**Expressive motion timing reference** (from `references/m3-expressive.md`):

| Change size | Standard M3 | M3 Expressive |
|-------------|-------------|---------------|
| Small       | 100ms       | 150–200ms     |
| Medium      | 250ms       | 400–500ms     |
| Large       | 300ms       | 500–700ms     |

**80/20 Rule:** 80% of interactions use standard M3 (fast, functional); 20% use expressive (key moments: FAB, onboarding, primary CTAs, screen transitions).

---

## Adaptive Design

### Window Size Classes

| Class    | Width      | Typical device          | Navigation pattern          |
|----------|------------|-------------------------|-----------------------------|
| Compact  | < 600dp    | Phone (portrait)        | NavigationBar (bottom)      |
| Medium   | 600–840dp  | Tablet portrait, foldable| NavigationRail (side)      |
| Expanded | > 840dp    | Tablet landscape, Desktop| NavigationDrawer (permanent)|

```kotlin
// Detect in commonMain (Compose Multiplatform 1.7+)
val windowSizeClass = currentWindowAdaptiveInfo().windowSizeClass

val isCompact  = windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.COMPACT
val isMedium   = windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.MEDIUM
val isExpanded = windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED
```

**Dependencies (already in this project via `libs.versions.toml`):**
```kotlin
// commonMain
implementation(libs.navigation3.ui)
implementation(libs.material3.adaptive.navigation3)
// Also available:
// org.jetbrains.compose.material3.adaptive:adaptive
// org.jetbrains.compose.material3.adaptive:adaptive-layout
// org.jetbrains.compose.material3.adaptive:adaptive-navigation
```

---

### Canonical Layout 1 — List-Detail

**When to use:** Browsing a list of items where each has a detail view (email, contacts, news, settings).

**Behavior:**
- **Compact:** Shows list OR detail (one at a time), back button returns to list
- **Medium/Expanded:** Shows list + detail side-by-side simultaneously

```kotlin
@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun ListDetailScreen() {
    // This pattern is already in LandingScreen.kt — extend it:
    val navigator = rememberListDetailPaneScaffoldNavigator<Int>()  // <Int> = item id type

    BackHandler(navigator.canNavigateBack()) {
        navigator.navigateBack()
    }

    ListDetailPaneScaffold(
        directive = navigator.scaffoldDirective,
        value = navigator.scaffoldValue,
        listPane = {
            AnimatedPane {
                ItemListPane(
                    onItemClick = { itemId ->
                        navigator.navigateTo(
                            pane = ListDetailPaneScaffoldRole.Detail,
                            contentKey = itemId,
                        )
                    }
                )
            }
        },
        detailPane = {
            AnimatedPane {
                val itemId = navigator.currentDestination?.contentKey
                if (itemId != null) {
                    ItemDetailPane(itemId = itemId)
                } else {
                    // Placeholder when nothing selected (expanded screens)
                    EmptyDetailPlaceholder()
                }
            }
        },
        // Optional third pane
        extraPane = {
            AnimatedPane { ExtraPane() }
        },
    )
}
```

**Pane width ratios (Material guidance):**
- List: ~33% — Detail: ~67% (Expanded)
- List: ~50% — Detail: ~50% (Medium)

**Check pane visibility to conditionally show UI:**
```kotlin
// Only show "Open comments" button when supporting pane is hidden
if (navigator.scaffoldValue[ListDetailPaneScaffoldRole.Extra] == PaneAdaptedValue.Hidden) {
    Button(onClick = { navigator.navigateTo(ListDetailPaneScaffoldRole.Extra) }) {
        Text("Show comments")
    }
}
```

---

### Canonical Layout 2 — Supporting Pane

**When to use:** Primary content + contextual supporting content (document editor + comments, video + related, shopping + details, media player + queue).

**Behavior:**
- **Compact:** Supporting pane hidden in BottomSheet or not shown; main pane full width
- **Medium:** Both panes 50/50
- **Expanded:** Main ~66%, Supporting ~33%

```kotlin
@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun SupportingPaneScreen() {
    val navigator = rememberSupportingPaneScaffoldNavigator<Nothing>()

    BackHandler(navigator.canNavigateBack()) {
        navigator.navigateBack()
    }

    SupportingPaneScaffold(
        directive = navigator.scaffoldDirective,
        value = navigator.scaffoldValue,
        mainPane = {
            AnimatedPane {
                MainContent(
                    onShowSupporting = {
                        navigator.navigateTo(SupportingPaneScaffoldRole.Supporting)
                    }
                )
            }
        },
        supportingPane = {
            AnimatedPane {
                SupportingContent()
            }
        },
        // Optional extra pane
        extraPane = {
            AnimatedPane { ExtraContent() }
        },
    )
}
```

**On Compact: show supporting content in BottomSheet instead:**
```kotlin
val isCompact = currentWindowAdaptiveInfo().windowSizeClass
    .windowWidthSizeClass == WindowWidthSizeClass.COMPACT

if (isCompact) {
    // Render SupportingContent inside ModalBottomSheet
} else {
    SupportingPaneScaffold(...)
}
```

---

### Canonical Layout 3 — Feed

**When to use:** Large collections of equivalent-weight content (news, social, photos, products). Items browsed without requiring selection to see detail.

**Behavior:** Grid adapts columns by window size. Larger items draw more attention — vary item sizes intentionally.

```kotlin
@Composable
fun FeedScreen() {
    val windowSizeClass = currentWindowAdaptiveInfo().windowSizeClass
    val columns = when (windowSizeClass.windowWidthSizeClass) {
        WindowWidthSizeClass.EXPANDED -> GridCells.Fixed(3)
        WindowWidthSizeClass.MEDIUM   -> GridCells.Fixed(2)
        else                          -> GridCells.Fixed(1)   // Compact
    }

    LazyVerticalGrid(
        columns = columns,
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxSize(),
    ) {
        // Full-width section header
        item(span = { GridItemSpan(maxLineSpan) }) {
            SectionHeader(title = "Top Stories")
        }
        // Regular feed items
        items(feedItems, key = { it.id }) { item ->
            FeedCard(item = item)
        }
        // Hero/featured item spanning all columns
        item(span = { GridItemSpan(maxLineSpan) }) {
            HeroCard(featuredItem)
        }
    }
}
```

**Grid sizing strategies:**
- `GridCells.Fixed(n)` — fixed column count, changes at breakpoints
- `GridCells.Adaptive(minSize = 160.dp)` — fills available width automatically
- `GridCells.FixedSize(200.dp)` — each cell exactly 200dp

---

### Adaptive Navigation (KMP)

> **Note:** `NavigationSuiteScaffold` is **not yet available in Compose Multiplatform**. Implement manually with conditional logic.

```kotlin
@Composable
fun AdaptiveNavigation(
    selectedDestination: Destination,
    onDestinationSelected: (Destination) -> Unit,
    content: @Composable () -> Unit,
) {
    val windowSizeClass = currentWindowAdaptiveInfo().windowSizeClass
    val isExpanded = windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED
    val isMedium   = windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.MEDIUM

    when {
        isExpanded -> {
            // Navigation Drawer (permanent)
            PermanentNavigationDrawer(
                drawerContent = {
                    PermanentDrawerSheet {
                        Destinations.forEach { dest ->
                            NavigationDrawerItem(
                                label = { Text(dest.label) },
                                icon = { Icon(dest.icon, dest.label) },
                                selected = selectedDestination == dest,
                                onClick = { onDestinationSelected(dest) },
                            )
                        }
                    }
                },
                content = content,
            )
        }
        isMedium -> {
            // Navigation Rail
            Row {
                NavigationRail {
                    Destinations.forEach { dest ->
                        NavigationRailItem(
                            icon = { Icon(dest.icon, dest.label) },
                            label = { Text(dest.label) },
                            selected = selectedDestination == dest,
                            onClick = { onDestinationSelected(dest) },
                        )
                    }
                }
                content()
            }
        }
        else -> {
            // Navigation Bar (Compact)
            Scaffold(
                bottomBar = {
                    NavigationBar {
                        Destinations.forEach { dest ->
                            NavigationBarItem(
                                icon = { Icon(dest.icon, dest.label) },
                                label = { Text(dest.label) },
                                selected = selectedDestination == dest,
                                onClick = { onDestinationSelected(dest) },
                            )
                        }
                    }
                },
                content = { padding -> Box(Modifier.padding(padding)) { content() } },
            )
        }
    }
}
```

---

## Usability & Applying M3 Expressive

### Research Backing

M3 Expressive is the most research-backed update in Material Design history:
- **46 studies**, 18,000+ participants globally
- Key UI elements spotted up to **4× faster** vs standard M3
- **87%** of 18–24 year-olds preferred expressive designs; positive across all ages
- Improved usability for users with varying movement and visual abilities
- *"No amount of emotion can compensate for a lack of clarity"* — usability always comes first

### Process: Start from User Need

1. **Identify core user journeys** — what are the 1–3 critical tasks users must complete?
2. **Map key moments** — onboarding, primary CTA, important transitions, success states
3. **Apply tactics intentionally** — expressive design enhances user journeys, not replaces them
4. **Maintain conventions** — do not replace familiar patterns (e.g. vertical lists) with unstructured layouts just to appear "modern"

### The 5 Fundamental Tactics

#### 1. Color
Use the full range of dynamic color roles — not just primary:

```kotlin
// Create visual hierarchy with color contrast
// Primary: main actions and active states
// Secondary: supporting elements
// Tertiary: accent, contrast, emphasis points
// Surface variants: grouped/contained content

// High-contrast containment (common region principle):
Card(
    colors = CardDefaults.cardColors(
        containerColor = MaterialTheme.colorScheme.primaryContainer,
    ),
    shape = MaterialTheme.shapes.large,
) {
    // Grouped related content inside a distinct color container
}
```

**Guidelines:**
- Use distinct primary, secondary, tertiary roles to build hierarchy
- Contrasting color on containers = "high-contrast containment" = faster element recognition
- Avoid monochromatic UI — color contrast guides user attention
- Dynamic color (Android 12+): `dynamicLightColorScheme()` / `dynamicDarkColorScheme()`

#### 2. Shape
Move beyond uniform corner radius — mix shapes to guide attention and create tension:

```kotlin
// Combine shapes from different scale levels:
// Standard button (medium shape) alongside a hero card (extraLarge shape)
// FAB with custom MaterialShape alongside rectangular content

// Expressive: use shapes from MaterialShapes library
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
Box(
    modifier = Modifier
        .size(56.dp)
        .clip(MaterialShapes.Cookie9Sided.toShape())  // non-rectangular hero element
        .background(MaterialTheme.colorScheme.primary)
)

// Mix corner radii intentionally — not everything the same radius:
Card(shape = MaterialTheme.shapes.extraLarge) { /* hero */ }
Chip(shape = MaterialTheme.shapes.small) { /* tag */ }
```

**Guidelines:**
- Combine classic rectangular + abstract shapes for visual tension
- Mix different corner radii — same radius everywhere is visually flat
- Use shape morphing for state changes instead of color alone
- Squircles (full-rounded) for profile pictures and avatar-like elements

#### 3. Size
Larger interactive elements improve scannability and accessibility:

```kotlin
// Make primary CTA visually larger than secondary actions
ExtendedFloatingActionButton(
    onClick = { /* primary action */ },
    modifier = Modifier.height(64.dp),  // larger than default 56dp
    text = { Text("Get started", style = MaterialTheme.typography.titleMedium) },
    icon = { Icon(Icons.Filled.ArrowForward, null) },
)

// Key content uses Display/Headline type, supporting content uses Body/Label
Text("$1,299", style = MaterialTheme.typography.displayMedium)  // price = hero
Text("per year", style = MaterialTheme.typography.bodySmall)    // supporting
```

**Guidelines:**
- Primary action: larger button height, heavier font weight
- Supporting/secondary: smaller, lighter
- Minimum touch target: always 48×48dp regardless of visual size (`minimumInteractiveComponentSize()`)

#### 4. Motion (Physics-Based)
M3 Expressive replaces duration-based animations with spring physics:

```kotlin
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
// Use MotionScheme tokens — they adapt to the theme's MotionScheme:
val motionScheme = MaterialTheme.motionScheme

// For spatial changes (position, scale, rotation):
val spatialSpec = motionScheme.defaultSpatialSpec<Float>()

// For content/effects (alpha, color):
val effectsSpec = motionScheme.defaultEffectsSpec<Float>()

// Manual spring for shape morphing:
val morphProgress by animateFloatAsState(
    targetValue = if (selected) 1f else 0f,
    animationSpec = spring(
        dampingRatio = Spring.DampingRatioMediumBouncy,
        stiffness = Spring.StiffnessMedium,
    ),
)
```

**Key moment patterns:**
```
FAB tap:            scale 1.0 → 0.92 → 1.0 (spring, medium bounce)
Screen transition:  sharedBounds() + shape morph
List item reveal:   stagger 80ms/item, translateY + fade
Icon state change:  scale 0.8 + rotate 15° → 1.0 + 0° (spring)
Loading:            LoadingIndicator() morphs through RoundedPolygon shapes
```

#### 5. Containment
Use color + shape containers to group related content — creates "common region" that helps users parse UI faster:

```kotlin
// High-contrast container = immediate visual grouping
Surface(
    color = MaterialTheme.colorScheme.surfaceVariant,
    shape = MaterialTheme.shapes.large,
    modifier = Modifier.padding(16.dp),
) {
    Column(modifier = Modifier.padding(16.dp)) {
        // Related content grouped inside container
        ActionButton()
        ActionButton()
        ActionButton()
    }
}

// Vibrant contained toolbar = expressive containment
HorizontalFloatingToolbar(
    colors = FloatingToolbarDefaults.vibrantFloatingToolbarColors(),
    // ...
)

// ContainedLoadingIndicator uses containment to frame the animation:
ContainedLoadingIndicator(
    containerColor = MaterialTheme.colorScheme.primaryContainer,
)
```

**Guidelines:**
- Containment is stronger than proximity alone for grouping perception
- Use `primaryContainer` / `secondaryContainer` / `tertiaryContainer` for contained UI zones
- Round containers (extraLarge shape or full) feel friendlier; rectangular containers feel structural

### Typography as Expressive Tactic

Create "editorial moments" with variable font capabilities:

```kotlin
// Hero text — heavy weight, large size (editorial moment)
Text(
    text = "Your balance",
    style = MaterialTheme.typography.displaySmall.copy(
        fontWeight = FontWeight.Black,  // variable font: 900
    ),
    color = MaterialTheme.colorScheme.primary,
)

// Contrasting supporting text — light weight
Text(
    text = "Updated just now",
    style = MaterialTheme.typography.labelMedium.copy(
        fontWeight = FontWeight.Light,  // variable font: 300
    ),
    color = MaterialTheme.colorScheme.onSurfaceVariant,
)

// Auto-sizing text to fill container:
BasicText(
    text = headlineText,
    style = MaterialTheme.typography.displayLarge,
    autoSize = TextAutoSize.StepBased(
        minFontSize = 24.sp,
        maxFontSize = 57.sp,
        stepSize = 2.sp,
    ),
)
```

**Guidelines:**
- Mix heavy (Black/Bold) + light (Light/Regular) weights on same screen for contrast
- Use `displayLarge`/`displayMedium` for hero numbers, prices, key metrics
- `headlineSmall`/`titleLarge` for section headers
- Keep body text at `bodyLarge`/`bodyMedium` — legibility over expression
- Apply expressive typography to max 1–2 elements per screen (editorial moments)

### Accessibility with Expressive Design

Expressive design has been shown to *improve* accessibility when applied correctly:

```kotlin
// Respect system animation settings:
val isReduceMotionEnabled = LocalAccessibilityManager.current?.isAnimationEnabled == false
val animSpec = if (isReduceMotionEnabled) {
    snap<Float>()
} else {
    motionScheme.defaultSpatialSpec()
}

// Large touch targets (always, regardless of visual size):
Modifier.minimumInteractiveComponentSize()  // ensures 48×48dp minimum

// Semantic descriptions for expressive/icon-only elements:
Icon(Icons.Filled.Add, contentDescription = "Add new item")

// High-contrast containment naturally improves accessibility:
// primaryContainer on surface = sufficient contrast ratio
```

---

## Workflows

### Implementing a new screen

1. Read `references/components.md` → select appropriate components
2. Read `references/foundations.md` → Layout → determine window size class strategy
3. Pick canonical layout: **List-Detail** / **Supporting Pane** / **Feed** (see section above)
4. Implement adaptive navigation (`NavigationBar`/`Rail`/`Drawer`) based on window size
5. Apply `MaterialExpressiveTheme` if not already wrapping the app
6. Add `@OptIn(ExperimentalMaterial3ExpressiveApi::class)` where needed
7. For expressive moments: identify key moment → apply one tactic (Color/Shape/Size/Motion/Containment)

### Choosing a canonical layout

| Screen type | Layout |
|-------------|--------|
| Items with detail (email, news, contacts) | **List-Detail** (`ListDetailPaneScaffold`) |
| Primary task + related tools (editor, video, shopping) | **Supporting Pane** (`SupportingPaneScaffold`) |
| Equivalent browsable content (gallery, social, feed) | **Feed** (`LazyVerticalGrid`) |
| Single-purpose screen | No canonical layout needed |

### Adding M3 Expressive to an existing screen

1. Identify core user journey and key moment (FAB, primary CTA, loading, transition, hero content)
2. Read `references/m3-expressive.md` → Design Tactics → 80/20 rule
3. Apply tactics in order of impact for the moment:
   - **Loading state** → `LoadingIndicator` / `ContainedLoadingIndicator`
   - **Multiple actions** → `ButtonGroup` or `FloatingActionButtonMenu`
   - **Contextual actions** → `HorizontalFloatingToolbar`
   - **State transition** → shape morph (`Morph` + `animateFloatAsState`)
   - **Hero content** → expressive typography (heavy weight + large size)
   - **Grouping** → containment (`Surface` with `primaryContainer`)
4. Ensure `MotionScheme.expressive()` is set at theme level

### Generating a custom color scheme

1. Read `references/styles.md` → Color
2. Use [Material Theme Builder](https://material-foundation.github.io/material-theme-builder/)
3. Generate `lightColorScheme(primary = ..., secondary = ..., ...)` and dark variant
4. Pass to `MaterialExpressiveTheme(colorScheme = ...)`

### Reviewing M3 compliance

1. Read `references/components.md` → Component Selection Guide
2. Validate: max 1 `FilledButton` per screen, touch targets ≥ 48×48dp
3. Read `references/foundations.md` → Accessibility → check WCAG contrast (4.5:1 text, 3:1 UI)
4. Read `references/styles.md` → check color roles are used semantically
5. Check adaptive layout responds correctly at Compact/Medium/Expanded breakpoints

---

## Quick Reference

### Button Hierarchy
```
Filled     → Primary action (max 1 per screen)
FilledTonal → Secondary action
Outlined   → Medium emphasis
Text       → Low emphasis / tertiary
IconButton → Compact/repeat actions
ButtonGroup → Multiple related actions with expressive animation
SplitButton → Primary + contextual secondary action
```

### Loading States
```
< 5 seconds, unknown   → LoadingIndicator (replaces CircularProgressIndicator indeterminate)
< 5 seconds, with bg   → ContainedLoadingIndicator
Known progress         → LoadingIndicator(progress = { ... })
Long/unknown           → CircularProgressIndicator or LinearProgressIndicator
```

### Toolbars vs App Bars
```
Page title + actions           → TopAppBar (Small/Medium/Large)
Floating contextual actions    → HorizontalFloatingToolbar
Vertical side actions          → VerticalFloatingToolbar
Multiple FAB actions           → FloatingActionButtonMenu (not speed dial)
```

### Canonical Layout Selection
```
List with selectable detail          → ListDetailPaneScaffold
Primary task + contextual side panel → SupportingPaneScaffold
Browsable equivalent content grid    → LazyVerticalGrid (Feed)
Single full-screen task              → Scaffold (no canonical layout)
```

### Navigation by Window Size
```
Compact  (<600dp)  → NavigationBar (bottom)
Medium   (600-840) → NavigationRail (side)
Expanded (>840dp)  → PermanentNavigationDrawer
Note: NavigationSuiteScaffold not yet available in KMP — implement manually
```

### Adaptive Grid Columns (Feed)
```
Compact  → 1 column   (GridCells.Fixed(1))
Medium   → 2 columns  (GridCells.Fixed(2))
Expanded → 3 columns  (GridCells.Fixed(3))
Dynamic  → GridCells.Adaptive(minSize = 160.dp)
```

### Expressive Tactics by Moment
```
Loading states (<5s)  → LoadingIndicator / ContainedLoadingIndicator
Multiple actions      → ButtonGroup / FloatingActionButtonMenu
Contextual toolbar    → HorizontalFloatingToolbar
Hero/key metric       → displayLarge + FontWeight.Black + primary color
Content grouping      → Surface(primaryContainer + large shape)
State change          → Morph shape animation (animateFloatAsState + spring)
Primary + secondary   → SplitButton
```

### Shape Scale Defaults
```
ExtraSmall  4dp   → chips, checkboxes
Small       8dp   → small buttons
Medium      12dp  → cards, buttons (standard)
Large       16dp  → FAB, large cards
ExtraLarge  28dp  → dialogs, bottom sheets
Full        9999  → pills, fully rounded
```

### M3 Expressive Checklist
- [ ] `MaterialExpressiveTheme` wraps app (not plain `MaterialTheme`)
- [ ] `MotionScheme.expressive()` set (default in expressive theme)
- [ ] `@OptIn(ExperimentalMaterial3ExpressiveApi::class)` on composables using new APIs
- [ ] Started from core user journey, not visual experimentation
- [ ] 80/20 balance maintained (80% standard, 20% expressive)
- [ ] Expressive tactics applied to key moments only (FAB, hero, transitions)
- [ ] Layout adapts at Compact / Medium / Expanded breakpoints
- [ ] Canonical layout chosen based on content type (list-detail / supporting / feed)
- [ ] Adaptive navigation: Bar / Rail / Drawer per window size
- [ ] `AccessibilityManager.isAnimationEnabled` respected (reduce motion)
- [ ] Touch targets ≥ 48×48dp (`minimumInteractiveComponentSize()`)
- [ ] Color contrast WCAG 4.5:1 (text) / 3:1 (UI components)
- [ ] Familiar interaction conventions preserved (no layout novelty that hurts usability)

---

## Resources

- Canonical layouts overview: https://m3.material.io/foundations/layout/canonical-layouts/overview
- List-Detail layout: https://m3.material.io/foundations/layout/canonical-layouts/list-detail
- Supporting Pane layout: https://m3.material.io/foundations/layout/canonical-layouts/supporting-pane
- Feed layout: https://m3.material.io/foundations/layout/canonical-layouts/feed
- Usability overview: https://m3.material.io/foundations/usability/overview
- Applying M3 Expressive tactics: https://m3.material.io/foundations/usability/applying-m-3-expressive
- M3 Expressive announcement: https://m3.material.io/blog/building-with-m3-expressive
- Motion theming: https://m3.material.io/blog/m3-expressive-motion-theming
- Shape morph: https://m3.material.io/styles/shape/shape-morph
- Google UX research: https://design.google/library/expressive-material-design-google-research
- Compose adaptive layouts: https://developer.android.com/develop/ui/compose/layouts/adaptive/canonical-layouts
- Adaptive layouts in KMP: https://kotlinlang.org/docs/multiplatform/compose-adaptive-layouts.html
- Compose material3 API: https://developer.android.com/reference/kotlin/androidx/compose/material3/package-summary
- Compose Multiplatform material3 API: https://kotlinlang.org/api/compose-multiplatform/material3/androidx.compose.material3/
- Material Theme Builder: https://material-foundation.github.io/material-theme-builder/
- Androidify case study: https://android-developers.googleblog.com/2025/05/androidify-building-delightful-ui-with-compose.html
