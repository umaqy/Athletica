package com.maxivankin.athletica.db.dao

import com.maxivankin.athletica.model.MuscleGroup

/** Template exercise joined with the exercise's display info. */
data class TemplateExerciseRow(
    val id: Long,
    val templateId: Long,
    val exerciseId: Long,
    val position: Int,
    val exerciseName: String,
    val muscleGroup: MuscleGroup
)

/** Workout exercise joined with the exercise's display info. */
data class WorkoutExerciseRow(
    val id: Long,
    val workoutId: Long,
    val exerciseId: Long,
    val position: Int,
    val exerciseName: String,
    val muscleGroup: MuscleGroup
)
