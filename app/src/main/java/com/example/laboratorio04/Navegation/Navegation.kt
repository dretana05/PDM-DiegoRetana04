package com.example.laboratorio04.Navegation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.laboratorio04.View.Greeting
import com.example.laboratorio04.ViewModel.GeneralViewModel
import kotlinx.serialization.Serializable

@Serializable
object RutaTarea

@Serializable
object RutaLista

@Composable
fun Nav() {
    val NavController = rememberNavController()
    val viewModel: GeneralViewModel = viewModel()

    NavHost(navController = NavController, startDestination = RutaTarea) {
        composable<RutaTarea> {
            Greeting(NavController, viewModel = viewModel)
        }
    }
}