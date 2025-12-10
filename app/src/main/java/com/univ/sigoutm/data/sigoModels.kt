package com.univ.sigoutm.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

//datos enviados usuario y contraseña)
data class LoginRequest(
    val username: String,
    val password: String
)

data class ApiResponse(
    @SerializedName("personFullName") val nombre: String,
    @SerializedName("username") val matricula: String,
    @SerializedName("register") val fechaRegistro: String,
    @SerializedName("active") val esActivo: Boolean,
    @SerializedName("email") val correo: String,
    @SerializedName("bearer") val token: String
)
@Entity(tableName = "tabla_usuario")
data class UsuarioEntity(
    @PrimaryKey val id: Int = 1,
    val nombre: String,
    val matricula: String,
    val fechaRegistro: String,
    val estatusTexto: String,
    val correo: String,
    val token: String
)