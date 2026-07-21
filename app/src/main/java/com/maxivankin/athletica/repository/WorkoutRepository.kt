package com.maxivankin.athletica.repository

import com.maxivankin.athletica.db.dao.TemplateDao
import com.maxivankin.athletica.db.dao.WorkoutDao
import com.maxivankin.athletica.db.dao.WorkoutExerciseRow
import com.maxivankin.athletica.db.entity.ExerciseSetEntity
import com.maxivankin.athletica.db.entity.WorkoutEntity
import com.maxivankin.athletica.db.entity.WorkoutExerciseEntity
import com.maxivankin.athletica.db.entity.WorkoutTemplateEntity
import com.maxivankin.athletica.model.WorkoutType
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

class WorkoutRepository(
    private val workoutDao: WorkoutDao,
    private val templateDao: TemplateDao
) {

    fun getWorkoutsForDate(date: LocalDate): Flow<List<WorkoutEntity>> = workoutDao.getWorkoutsForDate(date)

    fun getAllWorkoutsDesc(): Flow<List<WorkoutEntity>> = workoutDao.getAllWorkoutsDesc()

    fun getWorkoutDatesInRange(start: LocalDate, end: LocalDate): Flow<List<LocalDate>> =
        workoutDao.getWorkoutDatesInRange(start, end)

    fun getWorkoutById(id: Long): Flow<WorkoutEntity?> = workoutDao.getWorkoutById(id)

    suspend fun createBlankWorkout(date: LocalDate, type: WorkoutType): Long =
        workoutDao.insertWorkout(WorkoutEntity(date = date, type = type))

    suspend fun createWorkoutFromTemplate(date: LocalDate, template: WorkoutTemplateEntity): Long {
        val workoutId = workoutDao.insertWorkout(
            WorkoutEntity(date = date, type = WorkoutType.GYM, templateName = template.name)
        )
        val templateExercises = templateDao.getTemplateExercisesOnce(template.id)
        templateExercises.forEach { row ->
            workoutDao.insertWorkoutExercise(
                WorkoutExerciseEntity(workoutId = workoutId, exerciseId = row.exerciseId, position = row.position)
            )
        }
        return workoutId
    }

    suspend fun updateWorkout(workout: WorkoutEntity) = workoutDao.updateWorkout(workout)

    suspend fun deleteWorkout(workout: WorkoutEntity) = workoutDao.deleteWorkout(workout)

    fun getWorkoutExercises(workoutId: Long): Flow<List<WorkoutExerciseRow>> =
        workoutDao.getWorkoutExercises(workoutId)

    suspend fun addExerciseToWorkout(workoutId: Long, exerciseId: Long): Long {
        val nextPosition = workoutDao.getMaxExercisePosition(workoutId) + 1
        return workoutDao.insertWorkoutExercise(
            WorkoutExerciseEntity(workoutId = workoutId, exerciseId = exerciseId, position = nextPosition)
        )
    }

    suspend fun removeWorkoutExercise(id: Long) = workoutDao.deleteWorkoutExercise(id)

    fun getSets(workoutExerciseId: Long): Flow<List<ExerciseSetEntity>> = workoutDao.getSets(workoutExerciseId)

    suspend fun addSet(workoutExerciseId: Long, weightKg: Double?, reps: Int?): Long {
        val nextIndex = workoutDao.getMaxSetIndex(workoutExerciseId) + 1
        return workoutDao.insertSet(
            ExerciseSetEntity(workoutExerciseId = workoutExerciseId, setIndex = nextIndex, weightKg = weightKg, reps = reps)
        )
    }

    suspend fun updateSet(set: ExerciseSetEntity) = workoutDao.updateSet(set)

    suspend fun deleteSet(id: Long) = workoutDao.deleteSet(id)

    /** Sets from the most recent past workout that used this exercise, for prefill hints. */
    suspend fun getPreviousSets(exerciseId: Long, excludeWorkoutId: Long): List<ExerciseSetEntity> {
        val latestWorkoutExerciseId =
            workoutDao.findLatestWorkoutExerciseId(exerciseId, excludeWorkoutId) ?: return emptyList()
        return workoutDao.getSetsOnce(latestWorkoutExerciseId)
    }
}
