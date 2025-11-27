package com.example.tp11android.data

import com.google.gson.annotations.SerializedName
import java.util.Date

data class Compte(
    val id: Long? = null,
    val solde: Double,
    @SerializedName("dateCreation")
    val dateCreation: String? = null,
    val type: TypeCompte,
    @SerializedName("client")
    val client: Client? = null
)

