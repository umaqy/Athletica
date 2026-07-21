package com.maxivankin.athletica.ui.workout

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.maxivankin.athletica.db.dao.WorkoutExerciseRow
import com.maxivankin.athletica.db.entity.ExerciseSetEntity
import com.maxivankin.athletica.db.entity.WorkoutEntity
import com.maxivankin.athletica.repository.WorkoutRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class WorkoutEditorViewModel(
    private val workoutId: Long,
    private val workoutRepository: WorkoutRepository
) : ViewModel() {

    val workout: StateFlow<WorkoutEntity?> = workoutRepository.getWorkoutById(workoutId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val exercises: StateFlow<List<WorkoutExerciseRow>> = workoutRepository.getWorkoutExercises(workoutId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun setsFlow(workoutExerciseId: Long): Flow<List<ExerciseSetEntity>> =
        workoutRepository.getSets(workoutExerciseId)

    suspend fun loadPreviousSets(exerciseId: Long): List<ExerciseSetEntity> =
        workoutRepository.getPreviousSets(exerciseId, workoutId)

    fun addSet(workoutExerciseId: Long) {
        viewModelScope.launch { workoutRepository.addSet(workoutExerciseId, weightKg = null, reps = null) }
    }

    fun updateSet(set: ExerciseSetEntity, weightKg: Double?, reps: Int?) {
        viewModelScope.launch { workoutRepository.updateSet(set.copy(weightKg = weightKg, reps = reps)) }
    }

    fun deleteSet(id: Long) {
        viewModelScope.launch { workoutRepository.deleteSet(id) }
    }

    fun removeExercise(workoutExerciseId: Long) {
        viewModelScope.launch { workoutRepository.removeWorkoutExercise(workoutExerciseId) }
    }

    fun updateActivityFields(durationMinutes: Int?, distanceKm: Double?, note: String?) {
        viewModelScope.launch {
            val current = workout.value ?: return@launch
            workoutRepository.updateWorkout(
                current.copy(durationMinutes = durationMinutes, distanceKm = distanceKm, note = note)
            )
        }
    }

    fun deleteWorkout(onDeleted: () -> Unit) {
        viewModelScope.launch {
            workout.value?.let { workoutRepository.deleteWorkout(it) }
            onDeleted()
        }
    }
}
