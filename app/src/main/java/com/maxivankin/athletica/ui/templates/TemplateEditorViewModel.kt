package com.maxivankin.athletica.ui.templates

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.maxivankin.athletica.db.dao.TemplateExerciseRow
import com.maxivankin.athletica.repository.TemplateRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TemplateEditorViewModel(
    private val templateId: Long,
    private val templateRepository: TemplateRepository
) : ViewModel() {

    private val _templateName = MutableStateFlow("")
    val templateName: StateFlow<String> = _templateName.asStateFlow()

    val exercises: StateFlow<List<TemplateExerciseRow>> = templateRepository.getTemplateExercises(templateId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        viewModelScope.launch {
            _templateName.value = templateRepository.getTemplateById(templateId)?.name.orEmpty()
        }
    }

    fun removeExercise(templateExerciseId: Long) {
        viewModelScope.launch { templateRepository.removeTemplateExercise(templateExerciseId) }
    }
}
