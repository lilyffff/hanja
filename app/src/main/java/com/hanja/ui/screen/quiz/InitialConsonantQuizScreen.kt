package com.hanja.ui.screen.quiz

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.hanja.ui.theme.HanjaTheme
import com.hanja.viewmodel.QuizViewModel

@Composable
fun InitialConsonantQuizScreen(
    viewModel: QuizViewModel = viewModel()
) {
    val quizData = remember { viewModel.getInitialConsonantQuizData() }

    HanjaTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "초성 퀴즈",
                    style = MaterialTheme.typography.h4,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                quizData.forEach { quizItem ->
                    Text(
                        text = "초성: ${quizItem.initialConsonant}",
                        style = MaterialTheme.typography.h6,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                    Button(
                        onClick = { viewModel.checkAnswer(quizItem) },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(text = "정답 확인")
                    }
                }
            }
        }
    }
}