package com.maxivankin.athletica.ui.history

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import java.time.LocalDate
import java.time.format.DateTimeFormatter

private val titleFormatter = DateTimeFormatter.ofPattern("d MMMM yyyy")

@Composable
fun DayWorkoutsScreen(
    date: LocalDate,
    viewModel: DayWorkoutsViewModel,
    onWorkoutClick: (WorkoutEntity) -> Unit,
    onAddWorkout: () -> Unit,
    onBack: () -> Unit
) {
    val workouts by viewModel.workouts.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(date.format(titleFormatter)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Назад")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddWorkout) {
                Icon(Icons.Filled.Add, contentDescription = "Добавить тренировку")
            }
        }
    ) { padding ->
        if (workouts.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text("В этот день тренировок нет", style = MaterialTheme.typography.bodyLarge)
            }
        } else {
            LazyColumn(modifier = Modifier.padding(padding)) {
                items(workouts, key = { it.id }) { workout ->
                    WorkoutRow(workout = workout, showDate = false, onClick = { onWorkoutClick(workout) })
                }
            }
        }
    }
}
