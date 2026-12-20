package com.example.tugaskuliah

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme(
                colorScheme = lightColorScheme(primary = Purple, onPrimary = androidx.compose.ui.graphics.Color.White)
            ) {
                AppNav()
            }
        }
    }
}

@Composable
fun AppNav() {
    val nav = rememberNavController()
    val vm: AppViewModel = viewModel()
    val intArg = listOf(navArgument("id") { type = NavType.IntType })

    NavHost(navController = nav, startDestination = "login") {

        composable("login") {
            LoginScreen(
                vm,
                onSuccess = { nav.navigate("tasks") { popUpTo("login") { inclusive = true } } },
                onRegister = { nav.navigate("register") }
            )
        }
        composable("register") {
            RegisterScreen(
                vm,
                onBack = { nav.popBackStack() },
                onSuccess = { nav.navigate("tasks") { popUpTo("login") { inclusive = true } } }
            )
        }
        composable("tasks") {
            TaskListScreen(
                vm,
                onAdd = { nav.navigate("taskForm/-1") },
                onOpen = { nav.navigate("detail/$it") },
                onGroups = { nav.navigate("groups") { launchSingleTop = true } },
                onLogout = { vm.logout(); nav.navigate("login") { popUpTo(0) } }
            )
        }
        composable("taskForm/{id}", intArg) {
            TaskFormScreen(vm, it.arguments?.getInt("id") ?: -1, onBack = { nav.popBackStack() })
        }
        composable("detail/{id}", intArg) {
            TaskDetailScreen(
                vm, it.arguments?.getInt("id") ?: -1,
                onBack = { nav.popBackStack() },
                onEdit = { id -> nav.navigate("taskForm/$id") }
            )
        }
        composable("groups") {
            GroupListScreen(
                vm,
                onAdd = { nav.navigate("groupForm") },
                onOpen = { nav.navigate("group/$it") },
                onTasks = { nav.popBackStack("tasks", false) }
            )
        }
        composable("groupForm") {
            GroupFormScreen(vm, onBack = { nav.popBackStack() })
        }
        composable("group/{id}", intArg) {
            GroupDetailScreen(
                vm, it.arguments?.getInt("id") ?: -1,
                onBack = { nav.popBackStack() },
                onAddTask = { id -> nav.navigate("groupTaskForm/$id") }
            )
        }
        composable("groupTaskForm/{id}", intArg) {
            GroupTaskFormScreen(vm, it.arguments?.getInt("id") ?: -1, onBack = { nav.popBackStack() })
        }
    }
}