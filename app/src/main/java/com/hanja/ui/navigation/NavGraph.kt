package com.hanja.ui.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavHostController
import com.hanja.ui.screen.home.HomeScreen
import com.hanja.ui.screen.vocabulary.VocabularyScreen
import com.hanja.ui.screen.termdetail.TermDetailScreen
import com.hanja.ui.screen.quiz.QuizModeSelectScreen
import com.hanja.ui.screen.quiz.MultipleChoiceQuizScreen
import com.hanja.ui.screen.quiz.InitialConsonantQuizScreen
import com.hanja.ui.screen.quiz.HanjaMatchQuizScreen
import com.hanja.ui.screen.search.SearchScreen
import com.hanja.ui.screen.settings.SubjectManageScreen

fun NavGraphBuilder.hanjaNavGraph(navController: NavHostController) {
    navigation(startDestination = "home", route = "hanja_graph") {
        composable("home") { HomeScreen(navController) }
        composable("vocabulary") { VocabularyScreen(navController) }
        composable("term_detail/{termId}") { backStackEntry ->
            TermDetailScreen(navController, backStackEntry.arguments?.getString("termId"))
        }
        composable("quiz_mode_select") { QuizModeSelectScreen(navController) }
        composable("multiple_choice_quiz") { MultipleChoiceQuizScreen(navController) }
        composable("initial_consonant_quiz") { InitialConsonantQuizScreen(navController) }
        composable("hanja_match_quiz") { HanjaMatchQuizScreen(navController) }
        composable("search") { SearchScreen(navController) }
        composable("settings") { SubjectManageScreen(navController) }
    }
}