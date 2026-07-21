package com.maxivankin.athletica.ui.workout

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.maxivankin.athletica.model.WorkoutType

@Composable
fun NewWorkoutScreen(
    viewModel: NewWorkoutViewModel,
    onWorkoutCreated: (Long) -> Unit
) {
    val templates by viewModel.templates.collectAsStateWithLifecycle()

    Scaffold(topBar = { TopAppBar(title = { Text("Новая тренировка") }) }) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            Text("Тренажёрный зал", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            templates.forEach { template ->
                OutlinedButton(
                    onClick = { viewModel.createFromTemplate(template, onWorkoutCreated) },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                ) {
                    Text(template.name)
                }
            }
            Button(
                onClick = { viewModel.createBlank(WorkoutType.GYM, onWorkoutCreated) },
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
            ) {
                Text("Пустая тренировка")
            }

            Spacer(Modifier.height(16.dp))
            HorizontalDivider()
            Spacer(Modifier.height(16.dp))

            Text("Другое", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            OutlinedButton(
                onClick = { viewModel.createBlank(WorkoutType.FOOTBALL, onWorkoutCreated) },
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
            ) {
                Text(WorkoutType.FOOTBALL.displayName)
            }
            OutlinedButton(
                onClick = { viewModel.createBlank(WorkoutType.RUNNING, onWorkoutCreated) },
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
            ) {
                Text(WorkoutType.RUNNING.displayName)
            }
        }
    }
}
