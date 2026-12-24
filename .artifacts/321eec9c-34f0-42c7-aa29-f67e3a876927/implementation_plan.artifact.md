# Implementation Plan: ToonNews Android App

Build a native Android application for **ToonNews** (the bottomless cartoon & meme news feed powered by a multi-agent AI Creative Studio) adhering to the master architecture, UI aesthetics (`Bangers`, `Comic Neue`, off-white paper `#fffdf5`, ink `#18181b`, bold 3px borders, hard offset comic shadows), and data contract (`feed.json` / robust fallback deck). GitHub repository: `https://github.com/Fireflylabz21/ToonNews`.

## User Review Required

> [!IMPORTANT]
> - **Architecture Choice**: We will build this using modern **Jetpack Compose** + Material 3, Kotlin Coroutines, Coil, and custom Modifiers to replicate the exact comic book editorial styling (thick ink borders, hard offset comic shadows, halftone dot backgrounds, 3D flip card animations, tone selector `Roast`, `Deadpan`, `ELI5`, category chips, dual feed modes: Stack & Masonry).
> - **Native Android App**: Building a fully native Jetpack Compose app provides the best performance, smooth 3D flips, scroll-snap vertical feed, and native sharing/emoji reactions, perfectly matching the HTML frontend experience.

## Open Questions

- None. We have the complete single-file HTML frontend and master architecture spec (`toonnews_cartoon_feed_app.html` & `toonnews_master_architecture_build_prompt.md`).

## Proposed Changes

### [Android App Module] (`app/`)

#### [NEW] [build.gradle.kts](file:///C:/Users/Admin/Desktop/Toonnews/app/build.gradle.kts)
- Configure Android SDK 34/35, Compose BOM, Coil, Kotlin serialization, and Material 3 dependencies.

#### [NEW] [ToonNewsApplication.kt](file:///C:/Users/Admin/Desktop/Toonnews/app/src/main/java/com/toonnews/app/ToonNewsApplication.kt)
- Base Application class.

#### [NEW] [Data Models & Repository](file:///C:/Users/Admin/Desktop/Toonnews/app/src/main/java/com/toonnews/app/data/ToonItem.kt)
- Define `ToonItem`, `SpeechVoices`, category enums, and the built-in offline fallback deck matching the 11 stories from the HTML file.

#### [NEW] [ViewModel](file:///C:/Users/Admin/Desktop/Toonnews/app/src/main/java/com/toonnews/app/ui/ToonNewsViewModel.kt)
- Manage state: active category, active tone (`Roast`, `Deadpan`, `ELI5`), feed mode (`Stack`, `Masonry`), reactions, flipped state, and feed list.

#### [NEW] [Theme & Styling](file:///C:/Users/Admin/Desktop/Toonnews/app/src/main/java/com/toonnews/app/ui/theme/ToonTheme.kt)
- Define comic colors, custom modifiers for comic borders, hard offset shadows, and halftone patterns.

#### [NEW] [UI Components & Screens](file:///C:/Users/Admin/Desktop/Toonnews/app/src/main/java/com/toonnews/app/ui/screens/ToonFeedScreen.kt)
- **Top Sticky Bar**: Brand logo, Tone Selector, Feed Mode toggle, and 12 horizontally scrollable category chips.
- **Stack Mode & Masonry Mode**.
- **3D Flip Card**: Front face (Category/Source pill, Art slot with fallback, Speech bubble with live tone switch, Bangers headline, emoji reactions, Share & Fact-check flip button, Double-tap comic burst animation) ⇄ Back face (Fact check summary list, source link, return button).

## Verification Plan

### Automated Tests
- Gradle build test (`./gradlew assembleDebug`).

### Manual Verification
- Run app on Android emulator / connected device.
- Test tone switching (`Roast` -> `Deadpan` -> `ELI5`) live across cards.
- Test Stack mode vertical swipe and Masonry mode scrolling.
- Test card 3D flip to view facts and back.
