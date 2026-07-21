package com.maxivankin.athletica.ui.workout

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.maxivankin.athletica.db.dao.WorkoutExerciseRow
import com.maxivankin.athletica.db.entity.ExerciseSetEntity
import com.maxivankin.athletica.model.WorkoutType

@Composable
fun WorkoutEditorScreen(
    viewModel: WorkoutEditorViewModel,
    onAddExercise: () -> Unit,
    onDeleted: () -> Unit,
    onBack: () -> Unit
) {
    val workout by viewModel.workout.collectAsStateWithLifecycle()
    val exercises by viewModel.exercises.collectAsStateWithLifecycle()
    val currentWorkout = workout ?: return

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(currentWorkout.templateName ?: currentWorkout.type.displayName) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Назад")
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.deleteWorkout(onDeleted) }) {
                        Icon(Icons.Filled.Delete, contentDescription = "Удалить тренировку")
                    }
                }
            )
        }
    ) { padding ->
        when (currentWorkout.type) {
            WorkoutType.GYM -> LazyColumn(modifier = Modifier.padding(padding).padding(horizontal = 16.dp)) {
                items(exercises, key = { it.id }) { row ->
                    ExerciseCard(
                        row = row,
                        viewModel = viewModel,
                        modifier = Modifier.padding(vertical = 6.dp)
                    )
                }
                item {
                    Button(
                        onClick = onAddExercise,
                        modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp)
                    ) {
                        Icon(Icons.Filled.Add, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Добавить упражнение")
                    }
                }
            }

            WorkoutType.FOOTBALL, WorkoutType.RUNNING -> ActivityForm(
                durationMinutes = currentWorkout.durationMinutes,
                distanceKm = currentWorkout.distanceKm,
                note = currentWorkout.note,
                showDistance = currentWorkout.type == WorkoutType.RUNNING,
                onSave = { duration, distance, note -> viewModel.updateActivityFields(duration, distance, note) },
                modifier = Modifier.padding(padding).padding(16.dp)
            )
        }
    }
}

@Composable
private fun ExerciseCard(
    row: WorkoutExerciseRow,
    viewModel: WorkoutEditorViewModel,
    modifier: Modifier = Modifier
) {
    val sets by viewModel.setsFlow(row.id).collectAsStateWithLifecycle(initialValue = emptyList())
    var previousSets by remember(row.exerciseId) { mutableStateOf<List<ExerciseSetEntity>>(emptyList()) }

    LaunchedEffect(row.exerciseId) {
        previousSets = viewModel.loadPreviousSets(row.exerciseId)
    }

    Card(modifier = modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(row.exerciseName, style = MaterialTheme.typography.titleMedium)
                    Text(row.muscleGroup.displayName, style = MaterialTheme.typography.bodySmall)
                }
                IconButton(onClick = { viewModel.removeExercise(row.id) }) {
                    Icon(Icons.Filled.Close, contentDescription = "Убрать упражнение")
                }
            }

            if (previousSets.isNotEmpty()) {
                Text(
                    text = "Прошлый раз: " + previousSets.joinToString(", ") { formatSet(it) },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp, bottom = 8.dp)
                )
            }

            sets.forEachIndexed { index, set ->
                SetRow(
                    index = index + 1,
                    set = set,
                    onChange = { weight, reps -> viewModel.updateSet(set, weight, reps) },
                    onDelete = { viewModel.deleteSet(set.id) }
                )
            }

            TextButton(onClick = { viewModel.addSet(row.id) }) {
                Icon(Icons.Filled.Add, contentDescription = null)
                Spacer(Modifier.width(4.dp))
                Text("Подход")
            }
        }
    }
}

@Composable
private fun SetRow(
    index: Int,
    set: ExerciseSetEntity,
    onChange: (Double?, Int?) -> Unit,
    onDelete: () -> Unit
) {
    var weightText by remember(set.id) { mutableStateOf(set.weightKg?.toString() ?: "") }
    var repsText by remember(set.id) { mutableStateOf(set.reps?.toString() ?: "") }

    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp),
        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
    ) {
        Text("$index", modifier = Modifier.width(20.dp))
        OutlinedTextField(
            value = weightText,
            onValueChange = {
                weightText = it
                onChange(it.toDoubleOrNull(), repsText.toIntOrNull())
            },
            label = { Text("кг") },
            keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = KeyboardType.Decimal),
            modifier = Modifier.weight(1f).padding(horizontal = 4.dp)
        )
        OutlinedTextField(
            value = repsText,
            onValueChange = {
                repsText = it
                onChange(weightText.toDoubleOrNull(), it.toIntOrNull())
            },
            label = { Text("повт.") },
            keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.weight(1f).padding(horizontal = 4.dp)
        )
        IconButton(onClick = onDelete) {
            Icon(Icons.Filled.Close, contentDescription = "Удалить подход")
        }
    }
}

private fun formatSet(set: ExerciseSetEntity): String {
    val weight = set.weightKg?.let { "${it}кг" } ?: "-"
    val reps = set.reps?.let { "×$it" } ?: ""
    return "$weight$reps"
}

@Composable
private fun ActivityForm(
    durationMinutes: Int?,
    distanceKm: Double?,
    note: String?,
    showDistance: Boolean,
    onSave: (Int?, Double?, String?) -> Unit,
    modifier: Modifier = Modifier
) {
    var durationText by remember { mutableStateOf(durationMinutes?.toString() ?: "") }
    var distanceText by remember { mutableStateOf(distanceKm?.toString() ?: "") }
    var noteText by remember { mutableStateOf(note ?: "") }

    Column(modifier = modifier) {
        OutlinedTextField(
            value = durationText,
            onValueChange = { durationText = it },
            label = { Text("Длительность, мин") },
            keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
        if (showDistance) {
            OutlinedTextField(
                value = distanceText,
                onValueChange = { distanceText = it },
                label = { Text("Дистанция, км") },
                keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
        }
        OutlinedTextField(
            value = noteText,
            onValueChange = { noteText = it },
            label = { Text("Заметка") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(16.dp))
        Button(
            onClick = { onSave(durationText.toIntOrNull(), distanceText.toDoubleOrNull(), noteText.ifBlank { null }) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Сохранить")
        }
    }
}
