package com.hanja.ui.screen.quiz

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.hanja.data.model.Term
import com.hanja.ui.theme.HanjaTheme

@Composable
fun HanjaMatchQuizScreen(
    viewModel: QuizViewModel = viewModel()
) {
    val terms by viewModel.terms.collectAsState(initial = emptyList())
    var selectedTerm by remember { mutableStateOf<Term?>(null) }
    var userAnswer by remember { mutableStateOf("") }
    var isCorrect by remember { mutableStateOf<Boolean?>(null) }

    HanjaTheme {
        Scaffold(
            topBar = {
                TopAppBar(title = { Text("Hanja Match Quiz") })
            }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                if (terms.isNotEmpty()) {
                    selectedTerm = terms.random()
                    Text(text = "Match the meaning: ${selectedTerm.originalMeaning}")

                    Spacer(modifier = Modifier.height(16.dp))

                    TextField(
                        value = userAnswer,
                        onValueChange = { userAnswer = it },
                        label = { Text("Your Answer") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(onClick = {
                        isCorrect = userAnswer == selectedTerm.word
                    }) {
                        Text("Submit")
                    }

                    isCorrect?.let {
                        Text(
                            text = if (it) "Correct!" else "Incorrect. The answer was ${selectedTerm.word}.",
                            color = if (it) MaterialTheme.colors.primary else MaterialTheme.colors.error,
                            modifier = Modifier.padding(top = 16.dp)
                        )
                    }
                } else {
                    Text("Loading terms...")
                }
            }
        }
    }
}