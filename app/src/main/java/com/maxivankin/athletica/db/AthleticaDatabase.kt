package com.maxivankin.athletica.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.sqlite.db.SupportSQLiteDatabase
import com.maxivankin.athletica.db.dao.ExerciseDao
import com.maxivankin.athletica.db.dao.TemplateDao
import com.maxivankin.athletica.db.dao.WorkoutDao
import com.maxivankin.athletica.db.entity.ExerciseEntity
import com.maxivankin.athletica.db.entity.ExerciseSetEntity
import com.maxivankin.athletica.db.entity.TemplateExerciseEntity
import com.maxivankin.athletica.db.entity.WorkoutEntity
import com.maxivankin.athletica.db.entity.WorkoutExerciseEntity
import com.maxivankin.athletica.db.entity.WorkoutTemplateEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Database(
    entities = [
        ExerciseEntity::class,
        WorkoutTemplateEntity::class,
        TemplateExerciseEntity::class,
        WorkoutEntity::class,
        WorkoutExerciseEntity::class,
        ExerciseSetEntity::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AthleticaDatabase : RoomDatabase() {

    abstract fun exerciseDao(): ExerciseDao
    abstract fun templateDao(): TemplateDao
    abstract fun workoutDao(): WorkoutDao

    companion object {
        @Volatile
        private var instance: AthleticaDatabase? = null

        fun getInstance(context: Context, applicationScope: CoroutineScope): AthleticaDatabase {
            return instance ?: synchronized(this) {
                instance ?: build(context, applicationScope).also { instance = it }
            }
        }

        private fun build(context: Context, applicationScope: CoroutineScope): AthleticaDatabase =
            Room.databaseBuilder(
                context.applicationContext,
                AthleticaDatabase::class.java,
                "athletica.db"
            ).addCallback(object : Callback() {
                override fun onCreate(db: SupportSQLiteDatabase) {
                    super.onCreate(db)
                    applicationScope.launch {
                        getInstance(context, applicationScope).exerciseDao().insertAll(defaultExercises)
                    }
                }
            }).build()
    }
}
