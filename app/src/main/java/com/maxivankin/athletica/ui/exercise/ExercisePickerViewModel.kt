package com.maxivankin.athletica.ui.exercise

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.maxivankin.athletica.db.entity.ExerciseEntity
import com.maxivankin.athletica.model.MuscleGroup
import com.maxivankin.athletica.repository.ExerciseRepository
import com.maxivankin.athletica.repository.TemplateRepository
import com.maxivankin.athletica.repository.WorkoutRepository
import com.maxivankin.athletica.ui.navigation.ExercisePickerTarget
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ExercisePickerViewModel(
    private val targetType: String,
    private val targetId: Long,
    private val exerciseRepository: ExerciseRepository,
    private val workoutRepository: WorkoutRepository,
    private val templateRepository: TemplateRepository
) : ViewModel() {

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    val exercises: StateFlow<List<ExerciseEntity>> = _query
        .flatMapLatest { q -> if (q.isBlank()) exerciseRepository.getAll() else exerciseRepository.search(q) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun onQueryChange(newQuery: String) {
        _query.value = newQuery
    }

    fun selectExercise(exerciseId: Long, onDone: () -> Unit) {
        viewModelScope.launch {
            addToTarget(exerciseId)
            onDone()
        }
    }

    fun createAndSelect(name: String, muscleGroup: MuscleGroup, onDone: () -> Unit) {
        viewModelScope.launch {
            val id = exerciseRepository.createCustomExercise(name, muscleGroup)
            addToTarget(id)
            onDone()
        }
    }

    private suspend fun addToTarget(exerciseId: Long) {
        when (targetType) {
            ExercisePickerTarget.WORKOUT -> workoutRepository.addExerciseToWorkout(targetId, exerciseId)
            ExercisePickerTarget.TEMPLATE -> templateRepository.addExerciseToTemplate(targetId, exerciseId)
        }
    }
}
