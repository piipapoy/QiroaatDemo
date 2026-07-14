package com.qiroaat.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.qiroaat.app.feature.splash.SplashScreen
import com.qiroaat.app.feature.welcome.WelcomeScreen
import com.qiroaat.app.feature.onboarding.OnboardingScreen
import com.qiroaat.app.feature.assessment.AssessmentIntroScreen
import com.qiroaat.app.feature.assessment.AssessmentChoiceScreen
import com.qiroaat.app.feature.assessment.AssessmentSpeakingScreen
import com.qiroaat.app.feature.assessment.AssessmentTracingScreen
import com.qiroaat.app.feature.assessment.AssessmentResultScreen
import com.qiroaat.app.feature.home.HomeScreen
import com.qiroaat.app.feature.lesson.LessonIntroScreen
import com.qiroaat.app.feature.lesson.LearnLetterScreen
import com.qiroaat.app.feature.lesson.LetterComparisonScreen
import com.qiroaat.app.feature.voice.VoicePracticeScreen
import com.qiroaat.app.feature.tracing.TracingPracticeScreen
import com.qiroaat.app.feature.quiz.QuizScreen
import com.qiroaat.app.feature.dashboard.ParentDashboardScreen
import com.qiroaat.app.feature.history.HistoryScreen
import com.qiroaat.app.feature.doa.DoaScreen
import com.qiroaat.app.feature.settings.SettingsScreen
import com.qiroaat.app.data.dummy.DummyLetters

@Composable
fun QiroaatNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onSplashComplete = {
                    navController.navigate(Screen.Welcome.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Welcome.route) {
            WelcomeScreen(
                onContinue = {
                    navController.navigate(Screen.Onboarding.route)
                }
            )
        }

        composable(Screen.Onboarding.route) {
            OnboardingScreen(
                onComplete = {
                    navController.navigate(Screen.AssessmentIntro.route) {
                        popUpTo(Screen.Onboarding.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.AssessmentIntro.route) {
            AssessmentIntroScreen(
                onStartSpeaking = {
                    navController.navigate(Screen.AssessmentChoice.createRoute(1))
                }
            )
        }

        composable(
            route = Screen.AssessmentChoice.route,
            arguments = listOf(navArgument("groupIndex") { type = NavType.IntType })
        ) { backStackEntry ->
            val groupIndex = backStackEntry.arguments?.getInt("groupIndex") ?: 1

            AssessmentChoiceScreen(
                groupIndex = groupIndex,
                onNext = {
                    navController.navigate(Screen.AssessmentSpeaking.createRoute(groupIndex))
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = Screen.AssessmentSpeaking.route,
            arguments = listOf(navArgument("groupIndex") { type = NavType.IntType })
        ) { backStackEntry ->
            val groupIndex = backStackEntry.arguments?.getInt("groupIndex") ?: 1

            AssessmentSpeakingScreen(
                groupIndex = groupIndex,
                onNext = {
                    navController.navigate(Screen.AssessmentTracing.createRoute(groupIndex))
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = Screen.AssessmentTracing.route,
            arguments = listOf(navArgument("groupIndex") { type = NavType.IntType })
        ) { backStackEntry ->
            val groupIndex = backStackEntry.arguments?.getInt("groupIndex") ?: 1

            AssessmentTracingScreen(
                groupIndex = groupIndex,
                onNext = {
                    if (groupIndex < 2) {
                        navController.navigate(Screen.AssessmentChoice.createRoute(groupIndex + 1))
                    } else {
                        navController.navigate(Screen.AssessmentResult.route)
                    }
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.AssessmentResult.route) {
            AssessmentResultScreen(
                onStartLearning = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.AssessmentResult.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Home.route) {
            HomeScreen(
                onLetterClick = { letterId ->
                    navController.navigate(Screen.LessonIntro.createRoute(letterId))
                },
                navController = navController
            )
        }

        composable(
            route = Screen.LessonIntro.route,
            arguments = listOf(navArgument("letterId") { type = NavType.IntType })
        ) { backStackEntry ->
            val letterId = backStackEntry.arguments?.getInt("letterId") ?: 1
            LessonIntroScreen(
                letterId = letterId,
                onStartLesson = {
                    navController.navigate(Screen.LearnLetter.createRoute(letterId))
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.LearnLetter.route,
            arguments = listOf(navArgument("letterId") { type = NavType.IntType })
        ) { backStackEntry ->
            val letterId = backStackEntry.arguments?.getInt("letterId") ?: 1
            LearnLetterScreen(
                letterId = letterId,
                onNext = {
                    val comparisonId = DummyLetters.getComparisonLetter(letterId)?.id ?: 2
                    navController.navigate(Screen.LetterComparison.createRoute(letterId, comparisonId))
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.LetterComparison.route,
            arguments = listOf(
                navArgument("letterId") { type = NavType.IntType },
                navArgument("comparisonId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val letterId = backStackEntry.arguments?.getInt("letterId") ?: 1
            val comparisonId = backStackEntry.arguments?.getInt("comparisonId") ?: 2
            LetterComparisonScreen(
                letterId = letterId,
                comparisonId = comparisonId,
                onNext = {
                    navController.navigate(Screen.VoicePractice.createRoute(letterId))
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.VoicePractice.route,
            arguments = listOf(navArgument("letterId") { type = NavType.IntType })
        ) { backStackEntry ->
            val letterId = backStackEntry.arguments?.getInt("letterId") ?: 1
            VoicePracticeScreen(
                letterId = letterId,
                onNext = {
                    navController.navigate(Screen.TracingPractice.createRoute(letterId))
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.TracingPractice.route,
            arguments = listOf(navArgument("letterId") { type = NavType.IntType })
        ) { backStackEntry ->
            val letterId = backStackEntry.arguments?.getInt("letterId") ?: 1
            TracingPracticeScreen(
                letterId = letterId,
                onNext = {
                    navController.navigate(Screen.Quiz.createRoute(letterId))
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.Quiz.route,
            arguments = listOf(navArgument("letterId") { type = NavType.IntType })
        ) { backStackEntry ->
            val letterId = backStackEntry.arguments?.getInt("letterId") ?: 1
            QuizScreen(
                letterId = letterId,
                onComplete = {
                    navController.navigate(Screen.SessionResult.createRoute(letterId)) {
                        popUpTo(Screen.Home.route)
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.SessionResult.route,
            arguments = listOf(navArgument("letterId") { type = NavType.IntType })
        ) { backStackEntry ->
            val letterId = backStackEntry.arguments?.getInt("letterId") ?: 1
            SessionResultScreen(
                letterId = letterId,
                onHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Dashboard.route) {
            ParentDashboardScreen(
                onBack = { navController.popBackStack() },
                navController = navController
            )
        }

        composable(Screen.History.route) {
            HistoryScreen(
                onBack = { navController.popBackStack() },
                navController = navController
            )
        }

        composable(Screen.Doa.route) {
            DoaScreen(
                onBack = { navController.popBackStack() },
                navController = navController
            )
        }

        composable(Screen.Settings.route) {
            SettingsScreen(
                onBack = { navController.popBackStack() },
                navController = navController
            )
        }
    }
}

@Composable
private fun SessionResultScreen(
    letterId: Int,
    onHome: () -> Unit
) {
    SessionResultScreenContent(
        letterId = letterId,
        onHome = onHome
    )
}

@Composable
private fun SessionResultScreenContent(
    letterId: Int,
    onHome: () -> Unit
) {
    com.qiroaat.app.feature.lesson.SessionResultContent(
        letterId = letterId,
        onHome = onHome
    )
}
