package com.example.tp11android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tp11android.ui.screens.ClientDetailsScreen
import com.example.tp11android.ui.screens.ClientsScreen
import com.example.tp11android.ui.screens.ErrorScreen
import com.example.tp11android.ui.theme.TP11AndroidTheme
import com.example.tp11android.viewmodel.BanqueViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TP11AndroidTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    BanqueApp()
                }
            }
        }
    }
}

@Composable
fun BanqueApp() {
    val navController = rememberNavController()
    val viewModel: BanqueViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsState()
    
    // Afficher l'erreur si présente
    uiState.errorMessage?.let { error ->
        ErrorScreen(
            message = error,
            onRetry = {
                viewModel.clearError()
                viewModel.loadClients()
            },
            onDismiss = {
                viewModel.clearError()
            }
        )
    }
    
    NavHost(
        navController = navController,
        startDestination = "clients"
    ) {
        composable("clients") {
            ClientsScreen(
                clients = uiState.clients,
                isLoading = uiState.isLoading,
                onClientClick = { clientId ->
                    viewModel.loadClientDetails(clientId)
                    navController.navigate("client_details")
                },
                onRefresh = {
                    viewModel.loadClients()
                }
            )
        }
        
        composable("client_details") {
            ClientDetailsScreen(
                client = uiState.selectedClient,
                isLoading = uiState.isLoading,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}