package com.maxivankin.athletica.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.maxivankin.athletica.model.WorkoutType
import java.time.LocalDate

@Entity(tableName = "workouts")
data class WorkoutEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val date: LocalDate,
    val type: WorkoutType,
    val templateName: String? = null,
    val durationMinutes: Int? = null,
    val distanceKm: Double? = null,
    val note: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)
