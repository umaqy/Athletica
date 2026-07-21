package com.maxivankin.athletica.ui.exercise

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.maxivankin.athletica.model.MuscleGroup

@Composable
fun ExercisePickerScreen(
    viewModel: ExercisePickerViewModel,
    onExerciseSelected: () -> Unit,
    onBack: () -> Unit
) {
    val query by viewModel.query.collectAsStateWithLifecycle()
    val exercises by viewModel.exercises.collectAsStateWithLifecycle()
    var showCreateForm by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Выбор упражнения") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Назад")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(horizontal = 16.dp)) {
            OutlinedTextField(
                value = query,
                onValueChange = viewModel::onQueryChange,
                label = { Text("Поиск") },
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
            )

            if (showCreateForm) {
                CreateExerciseForm(
                    initialName = query,
                    onCreate = { name, group ->
                        viewModel.createAndSelect(name, group, onExerciseSelected)
                    },
                    onCancel = { showCreateForm = false }
                )
                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            } else {
                TextButton(onClick = { showCreateForm = true }) {
                    Text("+ Добавить новое упражнение")
                }
            }

            LazyColumn {
                items(exercises, key = { it.id }) { exercise ->
                    ListItem(
                        headlineContent = { Text(exercise.name) },
                        supportingContent = { Text(exercise.muscleGroup.displayName) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { viewModel.selectExercise(exercise.id, onExerciseSelected) }
                    )
                    HorizontalDivider()
                }
            }
        }
    }
}

@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
private fun CreateExerciseForm(
    initialName: String,
    onCreate: (String, MuscleGroup) -> Unit,
    onCancel: () -> Unit
) {
    var name by remember { mutableStateOf(initialName) }
    var selectedGroup by remember { mutableStateOf(MuscleGroup.OTHER) }

    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Название упражнения") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
        FlowRow {
            MuscleGroup.entries.forEach { group ->
                FilterChip(
                    selected = group == selectedGroup,
                    onClick = { selectedGroup = group },
                    label = { Text(group.displayName) },
                    modifier = Modifier.padding(end = 4.dp, bottom = 4.dp)
                )
            }
        }
        Spacer(Modifier.height(8.dp))
        Row {
            Button(onClick = { if (name.isNotBlank()) onCreate(name, selectedGroup) }) {
                Text("Добавить")
            }
            Spacer(Modifier.height(8.dp))
            TextButton(onClick = onCancel) {
                Text("Отмена")
            }
        }
    }
}
