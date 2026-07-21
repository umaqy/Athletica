package com.maxivankin.athletica.repository

import com.maxivankin.athletica.db.dao.TemplateDao
import com.maxivankin.athletica.db.dao.TemplateExerciseRow
import com.maxivankin.athletica.db.entity.TemplateExerciseEntity
import com.maxivankin.athletica.db.entity.WorkoutTemplateEntity
import kotlinx.coroutines.flow.Flow

class TemplateRepository(private val templateDao: TemplateDao) {

    fun getAllTemplates(): Flow<List<WorkoutTemplateEntity>> = templateDao.getAllTemplates()

    suspend fun getTemplateById(id: Long): WorkoutTemplateEntity? = templateDao.getTemplateById(id)

    fun getTemplateExercises(templateId: Long): Flow<List<TemplateExerciseRow>> =
        templateDao.getTemplateExercises(templateId)

    suspend fun getTemplateExercisesOnce(templateId: Long): List<TemplateExerciseRow> =
        templateDao.getTemplateExercisesOnce(templateId)

    suspend fun createTemplate(name: String): Long =
        templateDao.insertTemplate(WorkoutTemplateEntity(name = name))

    suspend fun deleteTemplate(template: WorkoutTemplateEntity) = templateDao.deleteTemplate(template)

    suspend fun addExerciseToTemplate(templateId: Long, exerciseId: Long): Long {
        val nextPosition = templateDao.getMaxPosition(templateId) + 1
        return templateDao.insertTemplateExercise(
            TemplateExerciseEntity(templateId = templateId, exerciseId = exerciseId, position = nextPosition)
        )
    }

    suspend fun removeTemplateExercise(id: Long) = templateDao.deleteTemplateExercise(id)
}
