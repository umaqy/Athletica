package com.maxivankin.athletica.ui.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.maxivankin.athletica.db.entity.WorkoutEntity
import com.maxivankin.athletica.repository.WorkoutRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class HistoryViewModel(workoutRepository: WorkoutRepository) : ViewModel() {

    val workouts: StateFlow<List<WorkoutEntity>> = workoutRepository.getAllWorkoutsDesc()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
}
