package com.example.lr3.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.lr3.ui.screens.AddProjectScreen
import com.example.lr3.ui.screens.DetailsProjectScreen
import com.example.lr3.ui.screens.ProjectsListScreen
import com.example.lr3.ui.viewmodel.ProjectsViewModel

sealed class Screen(val route: String) {
    object List : Screen("projects_list")
    object Add : Screen("add_project")
    object Details : Screen("project_details/{projectId}") {
        fun createRoute(projectId: Int) = "project_details/$projectId"
    }
}

@Composable
fun AppNavigation(viewModel: ProjectsViewModel = viewModel()) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.List.route) {

        // 1. Головний екран списку
        composable(Screen.List.route) {
            ProjectsListScreen(
                viewModel = viewModel,
                onAddClick = { navController.navigate(Screen.Add.route) },
                onProjectClick = { projectId ->
                    navController.navigate(Screen.Details.createRoute(projectId))
                }
            )
        }

        // 2. Справжній екран додавання
        composable(Screen.Add.route) {
            AddProjectScreen(
                onProjectCreated = { name, desc ->
                    viewModel.addProject(name, desc) // Зберігаємо проєкт
                    navController.popBackStack() // Повертаємось назад на список
                },
                onCancel = { navController.popBackStack() } // Повертаємось без збереження
            )
        }

        // 3. Справжній екран деталей з передачею ID
        composable(
            route = Screen.Details.route,
            arguments = listOf(navArgument("projectId") { type = NavType.IntType })
        ) { backStackEntry ->
            val projectId = backStackEntry.arguments?.getInt("projectId") ?: 0
            DetailsProjectScreen(
                projectId = projectId,
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onDeleted = {
                    viewModel.deleteProject(projectId) // Видаляємо з пам'яті
                    navController.popBackStack() // Повертаємось на список
                }
            )
        }
    }
}