package com.univ.sigoutm.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST

interface SigoApiService {
    @POST("auth") //endpoint /auth
    suspend fun login(@Body request: LoginRequest): ApiResponse
}

object RetrofitClient {
    private const val BASE_URL = "http://189.206.96.198:8080/ws/rest/"

    val api: SigoApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(SigoApiService::class.java)
    }
}

//bd offline
@Dao
interface UsuarioDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun guardarUsuario(usuario: UsuarioEntity)
    @Query("SELECT * FROM tabla_usuario WHERE id = 1 LIMIT 1")
    suspend fun obtenerUsuario(): UsuarioEntity?

    @Query("DELETE FROM tabla_usuario")
    suspend fun borrarSesion()
}

//Configuracion bd
@Database(entities = [UsuarioEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun usuarioDao(): UsuarioDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "sigo_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}