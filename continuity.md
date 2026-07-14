# Qiroaat Demo — Project Continuity

## Status
**Phase 1 — Foundation Complete.** APK build successful.

## What's Done
- Full Android project with Kotlin + Jetpack Compose + Navigation Compose
- Qiroaat theme (custom colors, typography)
- Reusable components: QiroaatButton, QiroaatCard, QiroaatTopBar, QiroaatBottomBar, LetterCard, ProgressDots
- Navigation with all 18 screen routes
- Dummy data layer (letters, reports, progress)
- Complete screen flow:
  - Splash -> Welcome -> Onboarding -> AssessmentIntro -> AssessmentSpeaking -> AssessmentTracing -> AssessmentResult
  - Home (Learning Path) -> LessonIntro -> LearnLetter -> LetterComparison
  - VoicePractice -> TracingPractice -> Quiz -> SessionResult
  - ParentDashboard, History, Doa, Settings
- Bottom navigation on main screens only (Home, Laporan, Riwayat, Doa, Profil)
- Simulated voice listening (2s delay with random success/retry)
- Local letter audio playback added for A, Ba, Ta, Tsa, Ja, Ha, and Kha using OGG clips in `app/src/main/res/raw/`
- Haptic feedback on tracing complete
- Build: `./gradlew assembleDebug` → `app-debug.apk` (~9MB)

## Architecture
```
com.qiroaat.app/
├── MainActivity.kt
├── QiroaatApp.kt (NavHost + Scaffold + BottomBar)
├── navigation/          (Screen routes, NavGraph)
├── core/theme/          (Color, Type, Theme)
├── core/components/     (Reusable UI)
├── core/model/          (Data classes)
├── data/dummy/          (Dummy data sources)
└── feature/             (14 feature packages)
```

## Key Decisions
- Compose BOM 2024.02.00, Kotlin 1.9.22, Compose Compiler 1.5.10
- Min SDK 26, Target SDK 34
- Package: `com.qiroaat.app`
- Font: system fallback (custom fonts later)
- No real AI/ML, Firebase, network, or location

## Next Steps (when ready)
1. Implement Canvas-based tracing with drawPath
2. Replace split demo alphabet clips with cleaner per-letter recordings if needed
3. Add TTS or MediaPlayer abstraction for slower/repeat playback settings
4. Add proper ViewModels per feature
5. Implement flow transition animations
6. Replace placeholder launcher icon with real design
7. Add font assets (Rubik, Lexend)
