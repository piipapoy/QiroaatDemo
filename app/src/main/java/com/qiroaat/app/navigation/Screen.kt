package com.qiroaat.app.navigation

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Welcome : Screen("welcome")
    data object Onboarding : Screen("onboarding")
    data object AssessmentIntro : Screen("assessment_intro")
    data object AssessmentChoice : Screen("assessment_choice/{groupIndex}") {
        fun createRoute(groupIndex: Int) = "assessment_choice/$groupIndex"
    }
    data object AssessmentSpeaking : Screen("assessment_speaking/{groupIndex}") {
        fun createRoute(groupIndex: Int) = "assessment_speaking/$groupIndex"
    }
    data object AssessmentTracing : Screen("assessment_tracing/{groupIndex}") {
        fun createRoute(groupIndex: Int) = "assessment_tracing/$groupIndex"
    }
    data object AssessmentResult : Screen("assessment_result")
    data object Home : Screen("home")
    data object LessonIntro : Screen("lesson_intro/{letterId}") {
        fun createRoute(letterId: Int) = "lesson_intro/$letterId"
    }
    data object LearnLetter : Screen("learn_letter/{letterId}") {
        fun createRoute(letterId: Int) = "learn_letter/$letterId"
    }
    data object LetterComparison : Screen("letter_comparison/{letterId}/{comparisonId}") {
        fun createRoute(letterId: Int, comparisonId: Int) = "letter_comparison/$letterId/$comparisonId"
    }
    data object VoicePractice : Screen("voice_practice/{letterId}") {
        fun createRoute(letterId: Int) = "voice_practice/$letterId"
    }
    data object TracingPractice : Screen("tracing_practice/{letterId}") {
        fun createRoute(letterId: Int) = "tracing_practice/$letterId"
    }
    data object Quiz : Screen("quiz/{letterId}") {
        fun createRoute(letterId: Int) = "quiz/$letterId"
    }
    data object SessionResult : Screen("session_result/{letterId}") {
        fun createRoute(letterId: Int) = "session_result/$letterId"
    }
    data object Dashboard : Screen("dashboard")
    data object History : Screen("history")
    data object Doa : Screen("doa")
    data object Settings : Screen("settings")

    companion object {
        val bottomNavRoutes = listOf(
            Home.route,
            History.route,
            Settings.route
        )
    }
}
