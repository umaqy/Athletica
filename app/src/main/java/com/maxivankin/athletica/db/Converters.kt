package com.maxivankin.athletica.db

import androidx.room.TypeConverter
import com.maxivankin.athletica.model.MuscleGroup
import com.maxivankin.athletica.model.WorkoutType
import java.time.LocalDate

class Converters {

    @TypeConverter
    fun fromEpochDay(epochDay: Long?): LocalDate? = epochDay?.let(LocalDate::ofEpochDay)

    @TypeConverter
    fun toEpochDay(date: LocalDate?): Long? = date?.toEpochDay()

    @TypeConverter
    fun fromWorkoutType(value: String?): WorkoutType? = value?.let(WorkoutType::valueOf)

    @TypeConverter
    fun toWorkoutType(type: WorkoutType?): String? = type?.name

    @TypeConverter
    fun fromMuscleGroup(value: String?): MuscleGroup? = value?.let(MuscleGroup::valueOf)

    @TypeConverter
    fun toMuscleGroup(group: MuscleGroup?): String? = group?.name
}
