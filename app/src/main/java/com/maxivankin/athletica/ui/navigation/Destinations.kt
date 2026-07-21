package com.maxivankin.athletica.ui.navigation

import java.time.LocalDate

object Destinations {
    const val CALENDAR = "calendar"
    const val HISTORY = "history"
    const val TEMPLATES = "templates"

    const val DAY_WORKOUTS = "day/{date}"
    const val NEW_WORKOUT = "workout/new/{date}"
    const val WORKOUT_EDITOR = "workout/{workoutId}"
    const val TEMPLATE_EDITOR = "template/{templateId}"

    /** [targetType] is one of [ExercisePickerTarget.WORKOUT] / [ExercisePickerTarget.TEMPLATE]. */
    const val EXERCISE_PICKER = "pick/{targetType}/{targetId}"

    fun dayWorkouts(date: LocalDate) = "day/$date"
    fun newWorkout(date: LocalDate) = "workout/new/$date"
    fun workoutEditor(workoutId: Long) = "workout/$workoutId"
    fun templateEditor(templateId: Long) = "template/$templateId"
    fun exercisePicker(targetType: String, targetId: Long) = "pick/$targetType/$targetId"
}

object ExercisePickerTarget {
    const val WORKOUT = "workout"
    const val TEMPLATE = "template"
}
