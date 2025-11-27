package com.example.tp11android.data.api

import com.example.tp11android.data.Client
import com.example.tp11android.data.Compte
import com.example.tp11android.data.TypeCompte
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface BanqueApiService {
    
    @GET("clients")
    suspend fun getClients(): Response<ClientsResponse>
    
    @GET("clients/{id}")
    suspend fun getClientById(@Path("id") id: Long): Response<Client>
    
    @GET("comptes")
    suspend fun getComptes(): Response<ComptesResponse>
    
    @GET("comptes/byType")
    suspend fun getComptesByType(@Query("t") type: TypeCompte): Response<List<Compte>>
    
    @GET("comptes/{id}")
    suspend fun getCompteById(@Path("id") id: Long): Response<Compte>
}

data class ClientsResponse(
    val _embedded: ClientsEmbedded? = null
)

data class ClientsEmbedded(
    val clients: List<Client>? = null
)

data class ComptesResponse(
    val _embedded: ComptesEmbedded? = null
)

data class ComptesEmbedded(
    val comptes: List<Compte>? = null
)

