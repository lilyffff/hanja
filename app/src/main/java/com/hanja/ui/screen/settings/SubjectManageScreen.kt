package com.hanja.ui.screen.settings

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.hanja.ui.theme.HanjaTheme

@Composable
fun SubjectManageScreen(viewModel: SettingsViewModel = viewModel()) {
    HanjaTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Top
            ) {
                Text(text = "Subject Management", style = MaterialTheme.typography.h5)

                Spacer(modifier = Modifier.height(16.dp))

                // Display the list of subjects
                val subjects = viewModel.getSubjects()
                for (subject in subjects) {
                    SubjectItem(subject = subject)
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(onClick = { viewModel.addSubject() }) {
                    Text(text = "Add Subject")
                }
            }
        }
    }
}

@Composable
fun SubjectItem(subject: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = 4.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = subject)
            IconButton(onClick = { /* Handle edit subject */ }) {
                Icon(Icons.Default.Edit, contentDescription = "Edit Subject")
            }
            IconButton(onClick = { /* Handle delete subject */ }) {
                Icon(Icons.Default.Delete, contentDescription = "Delete Subject")
            }
        }
    }
}