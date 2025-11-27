package com.example.tp11android.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tp11android.data.Client
import com.example.tp11android.data.Compte
import com.example.tp11android.data.TypeCompte
import com.example.tp11android.data.api.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class BanqueUiState(
    val clients: List<Client> = emptyList(),
    val comptes: List<Compte> = emptyList(),
    val selectedClient: Client? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class BanqueViewModel : ViewModel() {
    
    private val _uiState = MutableStateFlow(BanqueUiState())
    val uiState: StateFlow<BanqueUiState> = _uiState.asStateFlow()
    
    init {
        loadClients()
    }
    
    fun loadClients() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            try {
                val response = RetrofitClient.apiService.getClients()
                if (response.isSuccessful) {
                    val clients = response.body()?._embedded?.clients ?: emptyList()
                    _uiState.value = _uiState.value.copy(
                        clients = clients,
                        isLoading = false
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = "Erreur: ${response.code()}"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Erreur de connexion: ${e.message}"
                )
            }
        }
    }
    
    fun loadClientDetails(clientId: Long) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            try {
                val response = RetrofitClient.apiService.getClientById(clientId)
                if (response.isSuccessful) {
                    val client = response.body()
                    _uiState.value = _uiState.value.copy(
                        selectedClient = client,
                        isLoading = false
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = "Erreur: ${response.code()}"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Erreur de connexion: ${e.message}"
                )
            }
        }
    }
    
    fun loadComptesByType(type: TypeCompte) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            try {
                val response = RetrofitClient.apiService.getComptesByType(type)
                if (response.isSuccessful) {
                    val comptes = response.body() ?: emptyList()
                    _uiState.value = _uiState.value.copy(
                        comptes = comptes,
                        isLoading = false
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = "Erreur: ${response.code()}"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Erreur de connexion: ${e.message}"
                )
            }
        }
    }
    
    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}

