# SalatKu - Multi-Screen App and Navigation Patterns (M17)

SalatKu (Kotlin + Jetpack Compose) with Jetpack Navigation Compose added.

- Bottom navigation: Home, Tracker, Tasbih (state in `ShalatkuApp`).
- Tracker tab hosts a nested `NavHost` (`TrackerTabWithDetail.kt`) with type-safe routes
  `Home` and `PrayerDetail(name)` (`Destinations.kt`).
- Tapping a prayer row in the Tracker opens `PrayerDetailScreen`; Back pops the back stack.
- MVVM: `SalatKuViewModel` exposes `SalatKuUiState` via StateFlow.

Stack: AGP 9.1.1, Kotlin 2.2.10, Compose BOM 2024.09.00, Navigation Compose 2.9.8,
kotlinx-serialization-json 1.9.0, Gradle 9.3.1.

## M18 - Single top-level NavHost
- Satu `NavHost` di `ShalatkuApp`; `when (selected)` dihapus.
- Rute type-safe di `Destinations.kt`: `Home`, `Tracker`, `Tasbih`, `Log`, `PrayerDetail(name)`.
- `NavigationBar` 4 tab, disembunyikan di `PrayerDetail`.
- `navigateToTopLevel`: `popUpTo(Home){saveState}` + `launchSingleTop` + `restoreState`.
- `TrackerTabWithDetail.kt` usang (Task C) - hapus filenya.

## Coroutines - Async prayer-time loading
- `data/PrayerRepository.kt`: suspend functions with simulated delay (`Dispatchers.IO` via `withContext`).
- `SalatKuUiState`: `isLoading`, `errorMessage`, `reminder`.
- `SalatKuViewModel`: `loadPrayers()` (cancels the previous `loadJob`, loads prayers + reminder in parallel with `coroutineScope { async {...} }`, catches `IOException`) and `cancelLoading()`.
- `HomeScreen`: Load / Load (fail) / Cancel buttons, loading indicator, error and reminder text.

