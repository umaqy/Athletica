package com.maxivankin.athletica.db

import com.maxivankin.athletica.db.entity.ExerciseEntity
import com.maxivankin.athletica.model.MuscleGroup

/** Starter set of common gym exercises so the app isn't empty on first launch. */
val defaultExercises = listOf(
    ExerciseEntity(name = "Жим лёжа", muscleGroup = MuscleGroup.CHEST),
    ExerciseEntity(name = "Жим гантелей на наклонной", muscleGroup = MuscleGroup.CHEST),
    ExerciseEntity(name = "Отжимания на брусьях", muscleGroup = MuscleGroup.CHEST),
    ExerciseEntity(name = "Подтягивания", muscleGroup = MuscleGroup.BACK),
    ExerciseEntity(name = "Тяга штанги в наклоне", muscleGroup = MuscleGroup.BACK),
    ExerciseEntity(name = "Становая тяга", muscleGroup = MuscleGroup.BACK),
    ExerciseEntity(name = "Тяга верхнего блока", muscleGroup = MuscleGroup.BACK),
    ExerciseEntity(name = "Приседания со штангой", muscleGroup = MuscleGroup.LEGS),
    ExerciseEntity(name = "Жим ногами", muscleGroup = MuscleGroup.LEGS),
    ExerciseEntity(name = "Выпады с гантелями", muscleGroup = MuscleGroup.LEGS),
    ExerciseEntity(name = "Румынская тяга", muscleGroup = MuscleGroup.LEGS),
    ExerciseEntity(name = "Жим штанги стоя", muscleGroup = MuscleGroup.SHOULDERS),
    ExerciseEntity(name = "Махи гантелями в стороны", muscleGroup = MuscleGroup.SHOULDERS),
    ExerciseEntity(name = "Подъём штанги на бицепс", muscleGroup = MuscleGroup.ARMS),
    ExerciseEntity(name = "Французский жим", muscleGroup = MuscleGroup.ARMS),
    ExerciseEntity(name = "Скручивания", muscleGroup = MuscleGroup.CORE),
    ExerciseEntity(name = "Планка", muscleGroup = MuscleGroup.CORE)
)
