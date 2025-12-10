package com.univ.sigoutm.data

import android.util.Log
import retrofit2.HttpException
import java.io.IOException

class SigoRepository(private val api: SigoApiService, private val dao: UsuarioDao) {
    suspend fun login(user: String, pass: String): Result<UsuarioEntity> {
        return try {
            //Pedir a la api
            val respuestaApi = api.login(LoginRequest(user, pass))

            //pasar respuesta api a bd
            val usuarioNuevo = UsuarioEntity(
                nombre = respuestaApi.nombre,
                matricula = respuestaApi.matricula,
                fechaRegistro = respuestaApi.fechaRegistro,
                estatusTexto = if (respuestaApi.esActivo) "Activo (Inscrito)" else "Inactivo",
                correo = respuestaApi.correo,
                token = respuestaApi.token
            )

            //guardar bd
            dao.guardarUsuario(usuarioNuevo)
            Result.success(usuarioNuevo)
        } catch (e: Exception) {
            Log.e("SigoRepo", "Error login", e)

            // Lógica para diferenciar errores
            val errorMensaje = when (e) {
                is HttpException -> "Datos incorrectos"
                is IOException -> "No hay conexion a internet!!!"
                else -> "Error desconocido del sistema"
            }
            Result.failure(Exception(errorMensaje))
        }
    }

    suspend fun obtenerUsuarioLocal(): UsuarioEntity? {
        return dao.obtenerUsuario()
    }
    suspend fun cerrarSesion() {
        dao.borrarSesion()
    }
}