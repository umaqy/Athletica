package com.maxivankin.athletica.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.maxivankin.athletica.model.MuscleGroup

@Entity(tableName = "exercises")
data class ExerciseEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val muscleGroup: MuscleGroup,
    val isCustom: Boolean = false
)
