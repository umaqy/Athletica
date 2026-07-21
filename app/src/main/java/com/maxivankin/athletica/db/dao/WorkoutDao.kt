package com.maxivankin.athletica.db.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.maxivankin.athletica.db.entity.ExerciseSetEntity
import com.maxivankin.athletica.db.entity.WorkoutEntity
import com.maxivankin.athletica.db.entity.WorkoutExerciseEntity
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

@Dao
interface WorkoutDao {

    @Insert
    suspend fun insertWorkout(workout: WorkoutEntity): Long

    @Update
    suspend fun updateWorkout(workout: WorkoutEntity)

    @Delete
    suspend fun deleteWorkout(workout: WorkoutEntity)

    @Query("SELECT * FROM workouts WHERE id = :id")
    fun getWorkoutById(id: Long): Flow<WorkoutEntity?>

    @Query("SELECT * FROM workouts WHERE id = :id")
    suspend fun getWorkoutByIdOnce(id: Long): WorkoutEntity?

    @Query("SELECT * FROM workouts WHERE date = :date ORDER BY createdAt ASC")
    fun getWorkoutsForDate(date: LocalDate): Flow<List<WorkoutEntity>>

    @Query("SELECT * FROM workouts ORDER BY date DESC, createdAt DESC")
    fun getAllWorkoutsDesc(): Flow<List<WorkoutEntity>>

    @Query("SELECT DISTINCT date FROM workouts WHERE date BETWEEN :start AND :end")
    fun getWorkoutDatesInRange(start: LocalDate, end: LocalDate): Flow<List<LocalDate>>

    @Insert
    suspend fun insertWorkoutExercise(workoutExercise: WorkoutExerciseEntity): Long

    @Query("DELETE FROM workout_exercises WHERE id = :id")
    suspend fun deleteWorkoutExercise(id: Long)

    @Query(
        """
        SELECT we.id AS id, we.workoutId AS workoutId, we.exerciseId AS exerciseId,
               we.position AS position, e.name AS exerciseName, e.muscleGroup AS muscleGroup
        FROM workout_exercises we
        INNER JOIN exercises e ON e.id = we.exerciseId
        WHERE we.workoutId = :workoutId
        ORDER BY we.position ASC
        """
    )
    fun getWorkoutExercises(workoutId: Long): Flow<List<WorkoutExerciseRow>>

    @Query("SELECT COALESCE(MAX(position), -1) FROM workout_exercises WHERE workoutId = :workoutId")
    suspend fun getMaxExercisePosition(workoutId: Long): Int

    @Insert
    suspend fun insertSet(set: ExerciseSetEntity): Long

    @Update
    suspend fun updateSet(set: ExerciseSetEntity)

    @Query("DELETE FROM exercise_sets WHERE id = :id")
    suspend fun deleteSet(id: Long)

    @Query("SELECT * FROM exercise_sets WHERE workoutExerciseId = :workoutExerciseId ORDER BY setIndex ASC")
    fun getSets(workoutExerciseId: Long): Flow<List<ExerciseSetEntity>>

    @Query("SELECT COALESCE(MAX(setIndex), -1) FROM exercise_sets WHERE workoutExerciseId = :workoutExerciseId")
    suspend fun getMaxSetIndex(workoutExerciseId: Long): Int

    /** Finds the most recent workout_exercise entry for this exercise, in a workout other than [excludeWorkoutId]. */
    @Query(
        """
        SELECT we.id FROM workout_exercises we
        INNER JOIN workouts w ON w.id = we.workoutId
        WHERE we.exerciseId = :exerciseId AND w.id != :excludeWorkoutId
        ORDER BY w.date DESC, w.createdAt DESC
        LIMIT 1
        """
    )
    suspend fun findLatestWorkoutExerciseId(exerciseId: Long, excludeWorkoutId: Long): Long?

    @Query("SELECT * FROM exercise_sets WHERE workoutExerciseId = :workoutExerciseId ORDER BY setIndex ASC")
    suspend fun getSetsOnce(workoutExerciseId: Long): List<ExerciseSetEntity>
}
