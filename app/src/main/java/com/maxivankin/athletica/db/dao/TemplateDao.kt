package com.maxivankin.athletica.db.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.maxivankin.athletica.db.entity.TemplateExerciseEntity
import com.maxivankin.athletica.db.entity.WorkoutTemplateEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TemplateDao {

    @Insert
    suspend fun insertTemplate(template: WorkoutTemplateEntity): Long

    @Delete
    suspend fun deleteTemplate(template: WorkoutTemplateEntity)

    @Query("SELECT * FROM workout_templates ORDER BY name ASC")
    fun getAllTemplates(): Flow<List<WorkoutTemplateEntity>>

    @Query("SELECT * FROM workout_templates WHERE id = :id")
    suspend fun getTemplateById(id: Long): WorkoutTemplateEntity?

    @Insert
    suspend fun insertTemplateExercise(templateExercise: TemplateExerciseEntity): Long

    @Query("DELETE FROM template_exercises WHERE id = :id")
    suspend fun deleteTemplateExercise(id: Long)

    @Query(
        """
        SELECT te.id AS id, te.templateId AS templateId, te.exerciseId AS exerciseId,
               te.position AS position, e.name AS exerciseName, e.muscleGroup AS muscleGroup
        FROM template_exercises te
        INNER JOIN exercises e ON e.id = te.exerciseId
        WHERE te.templateId = :templateId
        ORDER BY te.position ASC
        """
    )
    fun getTemplateExercises(templateId: Long): Flow<List<TemplateExerciseRow>>

    @Query(
        """
        SELECT te.id AS id, te.templateId AS templateId, te.exerciseId AS exerciseId,
               te.position AS position, e.name AS exerciseName, e.muscleGroup AS muscleGroup
        FROM template_exercises te
        INNER JOIN exercises e ON e.id = te.exerciseId
        WHERE te.templateId = :templateId
        ORDER BY te.position ASC
        """
    )
    suspend fun getTemplateExercisesOnce(templateId: Long): List<TemplateExerciseRow>

    @Query("SELECT COALESCE(MAX(position), -1) FROM template_exercises WHERE templateId = :templateId")
    suspend fun getMaxPosition(templateId: Long): Int
}
