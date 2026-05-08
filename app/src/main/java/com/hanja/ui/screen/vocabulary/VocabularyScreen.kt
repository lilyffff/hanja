package com.hanja.ui.screen.vocabulary

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.hanja.data.model.Term
import com.hanja.ui.theme.HanjaTheme

@Composable
fun VocabularyScreen(navController: NavController, terms: List<Term>) {
    HanjaTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Vocabulary") },
                    backgroundColor = MaterialTheme.colors.primary
                )
            }
        ) { paddingValues ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                items(terms) { term ->
                    VocabularyItem(term) {
                        navController.navigate("termDetail/${term.word}")
                    }
                }
            }
        }
    }
}

@Composable
fun VocabularyItem(term: Term, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = 4.dp,
        onClick = onClick
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Text(text = term.word, style = MaterialTheme.typography.h6)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = term.subjectMeaning, style = MaterialTheme.typography.body2)
        }
    }
}