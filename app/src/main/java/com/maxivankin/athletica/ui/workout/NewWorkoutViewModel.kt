package com.maxivankin.athletica.ui.workout

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.maxivankin.athletica.db.entity.WorkoutTemplateEntity
import com.maxivankin.athletica.model.WorkoutType
import com.maxivankin.athletica.repository.TemplateRepository
import com.maxivankin.athletica.repository.WorkoutRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate

class NewWorkoutViewModel(
    private val date: LocalDate,
    private val workoutRepository: WorkoutRepository,
    templateRepository: TemplateRepository
) : ViewModel() {

    val templates: StateFlow<List<WorkoutTemplateEntity>> = templateRepository.getAllTemplates()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun createBlank(type: WorkoutType, onCreated: (Long) -> Unit) {
        viewModelScope.launch {
            val id = workoutRepository.createBlankWorkout(date, type)
            onCreated(id)
        }
    }

    fun createFromTemplate(template: WorkoutTemplateEntity, onCreated: (Long) -> Unit) {
        viewModelScope.launch {
            val id = workoutRepository.createWorkoutFromTemplate(date, template)
            onCreated(id)
        }
    }
}
