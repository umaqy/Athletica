package com.maxivankin.athletica.ui.common

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.maxivankin.athletica.db.entity.WorkoutEntity
import com.maxivankin.athletica.model.WorkoutType
import java.time.format.DateTimeFormatter

private val dateFormatter = DateTimeFormatter.ofPattern("d MMMM")

fun workoutTitle(workout: WorkoutEntity): String = when (workout.type) {
    WorkoutType.GYM -> workout.templateName ?: "Своя тренировка"
    WorkoutType.FOOTBALL -> WorkoutType.FOOTBALL.displayName
    WorkoutType.RUNNING -> WorkoutType.RUNNING.displayName
}

fun workoutSubtitle(workout: WorkoutEntity): String = when (workout.type) {
    WorkoutType.GYM -> "Тренажёрный зал"
    WorkoutType.FOOTBALL -> workout.durationMinutes?.let { "$it мин" } ?: ""
    WorkoutType.RUNNING -> listOfNotNull(
        workout.distanceKm?.let { "$it км" },
        workout.durationMinutes?.let { "$it мин" }
    ).joinToString(", ")
}

@Composable
fun WorkoutRow(
    workout: WorkoutEntity,
    showDate: Boolean,
    onClick: () -> Unit
) {
    ListItem(
        headlineContent = { Text(workoutTitle(workout)) },
        supportingContent = {
            val subtitle = workoutSubtitle(workout)
            val text = if (showDate) {
                val datePart = workout.date.format(dateFormatter)
                if (subtitle.isBlank()) datePart else "$datePart · $subtitle"
            } else subtitle
            if (text.isNotBlank()) Text(text)
        },
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick)
    )
}
