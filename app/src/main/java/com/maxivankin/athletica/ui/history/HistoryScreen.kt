package com.maxivankin.athletica.ui.history

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.maxivankin.athletica.db.entity.WorkoutEntity
import com.maxivankin.athletica.ui.common.WorkoutRow

@Composable
fun HistoryScreen(
    viewModel: HistoryViewModel,
    onWorkoutClick: (WorkoutEntity) -> Unit
) {
    val workouts by viewModel.workouts.collectAsStateWithLifecycle()

    Scaffold(topBar = { TopAppBar(title = { Text("История") }) }) { padding ->
        if (workouts.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text("Тренировок пока нет", style = MaterialTheme.typography.bodyLarge)
            }
        } else {
            LazyColumn(modifier = Modifier.padding(padding)) {
                items(workouts, key = { it.id }) { workout ->
                    WorkoutRow(workout = workout, showDate = true, onClick = { onWorkoutClick(workout) })
                }
            }
        }
    }
}
