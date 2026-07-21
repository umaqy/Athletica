package com.maxivankin.athletica.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.compose.viewModelFactory
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.maxivankin.athletica.AthleticaApplication
import com.maxivankin.athletica.ui.calendar.CalendarScreen
import com.maxivankin.athletica.ui.calendar.CalendarViewModel
import com.maxivankin.athletica.ui.exercise.ExercisePickerScreen
import com.maxivankin.athletica.ui.exercise.ExercisePickerViewModel
import com.maxivankin.athletica.ui.history.DayWorkoutsScreen
import com.maxivankin.athletica.ui.history.DayWorkoutsViewModel
import com.maxivankin.athletica.ui.history.HistoryScreen
import com.maxivankin.athletica.ui.history.HistoryViewModel
import com.maxivankin.athletica.ui.templates.TemplateEditorScreen
import com.maxivankin.athletica.ui.templates.TemplateEditorViewModel
import com.maxivankin.athletica.ui.templates.TemplateListScreen
import com.maxivankin.athletica.ui.templates.TemplateListViewModel
import com.maxivankin.athletica.ui.workout.NewWorkoutScreen
import com.maxivankin.athletica.ui.workout.NewWorkoutViewModel
import com.maxivankin.athletica.ui.workout.WorkoutEditorScreen
import com.maxivankin.athletica.ui.workout.WorkoutEditorViewModel
import java.time.LocalDate

private val topLevelRoutes = setOf(Destinations.CALENDAR, Destinations.HISTORY, Destinations.TEMPLATES)

@Composable
fun AthleticaApp() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            if (currentRoute in topLevelRoutes) {
                NavigationBar {
                    NavigationBarItem(
                        selected = currentRoute == Destinations.CALENDAR,
                        onClick = { navController.navigateToTab(Destinations.CALENDAR) },
                        icon = { Icon(Icons.Filled.DateRange, contentDescription = null) },
                        label = { Text("Календарь") }
                    )
                    NavigationBarItem(
                        selected = currentRoute == Destinations.HISTORY,
                        onClick = { navController.navigateToTab(Destinations.HISTORY) },
                        icon = { Icon(Icons.Filled.List, contentDescription = null) },
                        label = { Text("История") }
                    )
                    NavigationBarItem(
                        selected = currentRoute == Destinations.TEMPLATES,
                        onClick = { navController.navigateToTab(Destinations.TEMPLATES) },
                        icon = { Icon(Icons.Filled.Star, contentDescription = null) },
                        label = { Text("Шаблоны") }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Destinations.CALENDAR,
            modifier = Modifier.padding(padding)
        ) {
            composable(Destinations.CALENDAR) {
                val app = LocalContext.current.applicationContext as AthleticaApplication
                val vm: CalendarViewModel = viewModel(
                    factory = viewModelFactory { initializer { CalendarViewModel(app.workoutRepository) } }
                )
                CalendarScreen(
                    viewModel = vm,
                    onDayClick = { date -> navController.navigate(Destinations.dayWorkouts(date)) }
                )
            }

            composable(Destinations.HISTORY) {
                val app = LocalContext.current.applicationContext as AthleticaApplication
                val vm: HistoryViewModel = viewModel(
                    factory = viewModelFactory { initializer { HistoryViewModel(app.workoutRepository) } }
                )
                HistoryScreen(
                    viewModel = vm,
                    onWorkoutClick = { workout -> navController.navigate(Destinations.workoutEditor(workout.id)) }
                )
            }

            composable(Destinations.TEMPLATES) {
                val app = LocalContext.current.applicationContext as AthleticaApplication
                val vm: TemplateListViewModel = viewModel(
                    factory = viewModelFactory { initializer { TemplateListViewModel(app.templateRepository) } }
                )
                TemplateListScreen(
                    viewModel = vm,
                    onTemplateClick = { template -> navController.navigate(Destinations.templateEditor(template.id)) },
                    onTemplateCreated = { id -> navController.navigate(Destinations.templateEditor(id)) }
                )
            }

            composable(
                Destinations.DAY_WORKOUTS,
                arguments = listOf(navArgument("date") { type = NavType.StringType })
            ) { backStackEntry ->
                val app = LocalContext.current.applicationContext as AthleticaApplication
                val date = LocalDate.parse(backStackEntry.arguments?.getString("date"))
                val vm: DayWorkoutsViewModel = viewModel(
                    factory = viewModelFactory { initializer { DayWorkoutsViewModel(date, app.workoutRepository) } }
                )
                DayWorkoutsScreen(
                    date = date,
                    viewModel = vm,
                    onWorkoutClick = { workout -> navController.navigate(Destinations.workoutEditor(workout.id)) },
                    onAddWorkout = { navController.navigate(Destinations.newWorkout(date)) },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(
                Destinations.NEW_WORKOUT,
                arguments = listOf(navArgument("date") { type = NavType.StringType })
            ) { backStackEntry ->
                val app = LocalContext.current.applicationContext as AthleticaApplication
                val date = LocalDate.parse(backStackEntry.arguments?.getString("date"))
                val vm: NewWorkoutViewModel = viewModel(
                    factory = viewModelFactory {
                        initializer { NewWorkoutViewModel(date, app.workoutRepository, app.templateRepository) }
                    }
                )
                NewWorkoutScreen(
                    viewModel = vm,
                    onWorkoutCreated = { id ->
                        navController.navigate(Destinations.workoutEditor(id)) {
                            popUpTo(Destinations.dayWorkouts(date))
                        }
                    }
                )
            }

            composable(
                Destinations.WORKOUT_EDITOR,
                arguments = listOf(navArgument("workoutId") { type = NavType.LongType })
            ) { backStackEntry ->
                val app = LocalContext.current.applicationContext as AthleticaApplication
                val workoutId = backStackEntry.arguments?.getLong("workoutId") ?: 0L
                val vm: WorkoutEditorViewModel = viewModel(
                    factory = viewModelFactory { initializer { WorkoutEditorViewModel(workoutId, app.workoutRepository) } }
                )
                WorkoutEditorScreen(
                    viewModel = vm,
                    onAddExercise = {
                        navController.navigate(Destinations.exercisePicker(ExercisePickerTarget.WORKOUT, workoutId))
                    },
                    onDeleted = { navController.popBackStack() },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(
                Destinations.TEMPLATE_EDITOR,
                arguments = listOf(navArgument("templateId") { type = NavType.LongType })
            ) { backStackEntry ->
                val app = LocalContext.current.applicationContext as AthleticaApplication
                val templateId = backStackEntry.arguments?.getLong("templateId") ?: 0L
                val vm: TemplateEditorViewModel = viewModel(
                    factory = viewModelFactory { initializer { TemplateEditorViewModel(templateId, app.templateRepository) } }
                )
                TemplateEditorScreen(
                    viewModel = vm,
                    onAddExercise = {
                        navController.navigate(Destinations.exercisePicker(ExercisePickerTarget.TEMPLATE, templateId))
                    },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(
                Destinations.EXERCISE_PICKER,
                arguments = listOf(
                    navArgument("targetType") { type = NavType.StringType },
                    navArgument("targetId") { type = NavType.LongType }
                )
            ) { backStackEntry ->
                val app = LocalContext.current.applicationContext as AthleticaApplication
                val targetType = backStackEntry.arguments?.getString("targetType") ?: ExercisePickerTarget.WORKOUT
                val targetId = backStackEntry.arguments?.getLong("targetId") ?: 0L
                val vm: ExercisePickerViewModel = viewModel(
                    factory = viewModelFactory {
                        initializer {
                            ExercisePickerViewModel(
                                targetType,
                                targetId,
                                app.exerciseRepository,
                                app.workoutRepository,
                                app.templateRepository
                            )
                        }
                    }
                )
                ExercisePickerScreen(
                    viewModel = vm,
                    onExerciseSelected = { navController.popBackStack() },
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}

private fun NavController.navigateToTab(route: String) {
    navigate(route) {
        popUpTo(graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}
