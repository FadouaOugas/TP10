package com.example.tp11android.data

import com.google.gson.annotations.SerializedName

data class Client(
    val id: Long? = null,
    val nom: String,
    val email: String,
    @SerializedName("comptes")
    val comptes: List<Compte>? = null
)

