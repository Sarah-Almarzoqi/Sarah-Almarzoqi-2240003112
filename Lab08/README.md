# Lab 08: StudyPlanner – State Management & ViewModel in Jetpack Compose
**Course:** CSC402 – Mobile Application Programming  
**Project Name:** StudyPlanner  
**Package Name:** `com.example.studyplanner`  
**Language:** Kotlin | **UI:** Jetpack Compose  

---

## 📖 Overview & Objectives

Lab 08 demonstrates modern Android Architecture patterns using Jetpack Compose, `ViewModel`, `StateFlow`, `Coroutines`, and the Repository pattern. 

The **StudyPlanner** app simulates loading daily study tasks from a fake repository with an artificial network/database delay, displaying a loading indicator, handling user interactions (checking/unchecking tasks), showing transient Snackbar messages, providing context help, and preserving state across configuration changes (e.g., screen rotation).

---

## 🏗️ Project Structure

The project consists of six core Kotlin files under package `com.example.studyplanner`:

```
app/src/main/java/com/example/studyplanner/
├── StudyTask.kt           # Data model representing a study task item
├── TodayUiState.kt        # Data class capturing UI state (loading, task list, message)
├── FakeTaskRepository.kt  # Data repository layer simulating asynchronous data loading
├── TodayViewModel.kt      # ViewModel holding UI state, surviving configuration changes
├── TodayScreen.kt         # Jetpack Compose UI composables (TodayRoute, TodayScreen, TaskRow)
└── MainActivity.kt        # Main Activity entry point launching StudyPlannerTheme & TodayRoute
```

---

## ⚙️ Gradle & Dependencies Configuration

The following lifecycle dependencies are configured in `app/build.gradle.kts`:

```kotlin
dependencies {
    // viewModel() inside composables
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.11.0")
    // collectAsStateWithLifecycle()
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.11.0")
}
```

### 💡 Dependency Compatibility Note
Gradle highlights a minor recommendation that version `2.11.1` is available. However, version `2.11.0` specified in the lecture guide is fully compatible with Jetpack Compose BOM `2026.02.01` and Kotlin `2.2.10`, building cleanly without any compilation or runtime issues.

---

## 🚀 How to Open, Build, and Run in Android Studio

1. **Open Project:** Launch Android Studio, click **Open**, and select the project directory.
2. **Sync Gradle:** Allow Gradle Sync to finish automatically (or click **Sync Now**).
3. **Build Project:** Select **Build > Make Project** (or press `Ctrl+F9` / `Cmd+F9`).
4. **Run Project:** Choose an Android Virtual Device (API 26+) and click **Run** (`Shift+F10`).

---

## 🧪 Testing the 5 Experiments (Pages 13–14)

1. **Experiment 1 (Screen Rotation):** Run app. Rotate device during loading or after checking a task. State is preserved and spinner does not reappear.
2. **Experiment 2 (Load Delay):** In `FakeTaskRepository.kt`, change `delay(1500L)` to `delay(5000L)`. The spinner stays 5s and Help button remains clickable. Restore `delay(1500L)` afterward.
3. **Experiment 3 (Thread Blocking):** In `FakeTaskRepository.kt`, change `delay(1500L)` to `Thread.sleep(1500L)`. The UI freezes/blanks because the main thread is blocked. Restore `delay(1500L)` afterward.
4. **Experiment 4 (ViewModel State):** In `TodayViewModel.kt`, change `"Marked as done"` to `"Well done!"`. Checking a task shows "Well done!". Restore `"Marked as done"` afterward.
5. **Experiment 5 (Add Data Item):** In `FakeTaskRepository.kt`, add a 4th `StudyTask(4, "Prepare presentation", "Mobile Apps")`. It displays automatically without UI changes. Restore afterward.

---

## ✅ Requirement Checklist

- [x] Initial Loading Spinner (1.5s delay)
- [x] Automatic Task Display (3 study tasks)
- [x] Checking and unchecking tasks
- [x] "Marked as done" Snackbar display
- [x] Help button displaying "Tick a task when you finish it"
- [x] Preserving screen state during device rotation
- [x] All 6 Kotlin files with exact PDF code & imports
- [x] Gradle dependencies configured properly
