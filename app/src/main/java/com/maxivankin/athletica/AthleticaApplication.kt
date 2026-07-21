package com.maxivankin.athletica

import android.app.Application
import com.maxivankin.athletica.db.AthleticaDatabase
import com.maxivankin.athletica.repository.ExerciseRepository
import com.maxivankin.athletica.repository.TemplateRepository
import com.maxivankin.athletica.repository.WorkoutRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob

class AthleticaApplication : Application() {

    private val applicationScope = CoroutineScope(SupervisorJob())

    private val database by lazy { AthleticaDatabase.getInstance(this, applicationScope) }

    val exerciseRepository by lazy { ExerciseRepository(database.exerciseDao()) }
    val templateRepository by lazy { TemplateRepository(database.templateDao()) }
    val workoutRepository by lazy { WorkoutRepository(database.workoutDao(), database.templateDao()) }
}
