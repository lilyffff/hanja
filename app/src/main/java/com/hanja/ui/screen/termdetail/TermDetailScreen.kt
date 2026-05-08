package com.hanja.ui.screen.termdetail

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.hanja.data.model.Term
import com.hanja.ui.theme.HanjaTheme

@Composable
fun TermDetailScreen(
    termId: String,
    viewModel: TermDetailViewModel = viewModel()
) {
    val term: Term? = viewModel.getTermById(termId)

    HanjaTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            term?.let {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = it.word,
                        style = MaterialTheme.typography.headlineMedium
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Original Meaning: ${it.originalMeaning}",
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Subject Meaning: ${it.subjectMeaning}",
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(onClick = { /* Navigate to Quiz */ }) {
                        Text(text = "Take Quiz")
                    }
                }
            } ?: run {
                // Handle case where term is not found
                Text(text = "Term not found", style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}