package com.maxivankin.athletica.repository

import com.maxivankin.athletica.db.dao.ExerciseDao
import com.maxivankin.athletica.db.entity.ExerciseEntity
import com.maxivankin.athletica.model.MuscleGroup
import kotlinx.coroutines.flow.Flow

class ExerciseRepository(private val exerciseDao: ExerciseDao) {

    fun getAll(): Flow<List<ExerciseEntity>> = exerciseDao.getAll()

    fun search(query: String): Flow<List<ExerciseEntity>> = exerciseDao.search(query)

    suspend fun getById(id: Long): ExerciseEntity? = exerciseDao.getById(id)

    suspend fun createCustomExercise(name: String, muscleGroup: MuscleGroup): Long =
        exerciseDao.insert(ExerciseEntity(name = name, muscleGroup = muscleGroup, isCustom = true))
}
