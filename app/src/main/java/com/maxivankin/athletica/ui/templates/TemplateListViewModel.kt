package com.maxivankin.athletica.ui.templates

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.maxivankin.athletica.db.entity.WorkoutTemplateEntity
import com.maxivankin.athletica.repository.TemplateRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TemplateListViewModel(private val templateRepository: TemplateRepository) : ViewModel() {

    val templates: StateFlow<List<WorkoutTemplateEntity>> = templateRepository.getAllTemplates()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun createTemplate(name: String, onCreated: (Long) -> Unit) {
        viewModelScope.launch {
            val id = templateRepository.createTemplate(name)
            onCreated(id)
        }
    }

    fun deleteTemplate(template: WorkoutTemplateEntity) {
        viewModelScope.launch { templateRepository.deleteTemplate(template) }
    }
}
