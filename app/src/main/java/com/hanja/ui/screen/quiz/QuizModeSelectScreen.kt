package com.hanja.ui.screen.quiz

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun QuizModeSelectScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("퀴즈 모드 선택") },
                backgroundColor = MaterialTheme.colors.primary
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("원하는 퀴즈 모드를 선택하세요.", style = MaterialTheme.typography.h6)

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { navController.navigate("multiple_choice_quiz") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("객관식 퀴즈")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { navController.navigate("initial_consonant_quiz") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("초성 퀴즈")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { navController.navigate("hanja_match_quiz") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("한자 매칭 퀴즈")
            }
        }
    }
}