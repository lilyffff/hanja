package com.hanja.ui.screen.quiz

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.hanja.data.model.Term
import com.hanja.ui.screen.quiz.QuizViewModel

@Composable
fun MultipleChoiceQuizScreen(
    viewModel: QuizViewModel = viewModel(),
    onQuizComplete: () -> Unit
) {
    val currentQuestion by viewModel.currentQuestion.collectAsState()
    val options by viewModel.options.collectAsState()
    val selectedOption by viewModel.selectedOption.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = currentQuestion?.subjectMeaning ?: "", style = MaterialTheme.typography.h6)

        Spacer(modifier = Modifier.height(16.dp))

        options.forEach { option ->
            Button(
                onClick = { viewModel.selectOption(option) },
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = if (selectedOption == option) MaterialTheme.colors.primary else MaterialTheme.colors.secondary
                )
            ) {
                Text(text = option.word)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                viewModel.submitAnswer()
                if (viewModel.isQuizComplete()) {
                    onQuizComplete()
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = selectedOption != null
        ) {
            Text(text = "Submit Answer")
        }
    }
}