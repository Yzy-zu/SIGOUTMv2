package com.univ.sigoutm.ui

import androidx.compose.ui.res.painterResource
import com.univ.sigoutm.R
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.univ.sigoutm.data.UsuarioEntity

//Colores institucionales
val GreenUtm = Color(0xFF009688)
val GreenDark = Color(0xFF00695C)
val BackgroundGray = Color(0xFFF5F7FA)

//Pantalla de login :v
@Composable
fun LoginScreen(
    onLoginClick: (String, String) -> Unit,
    errorMessage: String?,
    isLoading: Boolean
) {
    // Usamos rememberSaveable para que NO se borre si giras la pantalla o hay error
    var matricula by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var passwordVisible by rememberSaveable { mutableStateOf(false) }

    //fondo con degradado elegante
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(GreenUtm, GreenDark)
                )
            )
    ) {
        Card(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(24.dp)
                .fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(8.dp),
            shape = RoundedCornerShape(24.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(32.dp)
                    .verticalScroll(rememberScrollState()), //Scroll por si el teclado estorba
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                //Logo icono sigo
                Image(
                    painter = painterResource(id = R.drawable.ic_launcher_foreground), // Dejé tu icono genérico
                    contentDescription = "Logo SIGO",
                    modifier = Modifier.size(120.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "SIGO | UTM",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = GreenDark
                )

                Text(
                    text = "Acceso Alumnos",
                    fontSize = 14.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(32.dp))

                //Campo Matricula
                OutlinedTextField(
                    value = matricula,
                    onValueChange = { matricula = it },
                    label = { Text("Matrícula") },
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = GreenUtm,
                        focusedLabelColor = GreenUtm
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                //campo de contraseña
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Contraseña") },
                    leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null) },
                    trailingIcon = {
                        IconButton(onClick = { passwordVisible = !passwordVisible }) {
                            Icon(
                                imageVector = if (passwordVisible) Icons.Outlined.Visibility else Icons.Outlined.VisibilityOff,
                                contentDescription = "Ver contraseña"
                            )
                        }
                    },
                    visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = GreenUtm,
                        focusedLabelColor = GreenUtm
                    )
                )

                //Mensaje de error
                AnimatedVisibility(visible = errorMessage != null) {
                    Text(
                        text = errorMessage ?: "",
                        color = MaterialTheme.colorScheme.error,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                //Boton con estado de carga
                Button(
                    onClick = { onLoginClick(matricula, password) },
                    colors = ButtonDefaults.buttonColors(containerColor = GreenUtm),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    enabled = !isLoading //deshabilitar si está cargando
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(
                            color = Color.White,
                            modifier = Modifier.size(24.dp),
                            strokeWidth = 2.dp
                        )
                    } else {
                        Text("INICIAR SESIÓN", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        //Texto de pie de paginap
        Text(
            text = "Universidad Tecnológica de Morelia",
            color = Color.White.copy(alpha = 0.7f),
            fontSize = 12.sp,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 24.dp)
        )
    }
}

//Pantalla 2
@Composable
fun HomeScreen(
    usuario: UsuarioEntity,
    onLogoutClick: () -> Unit
) {
    Scaffold(
        bottomBar = { BottomNavBar() },
        containerColor = BackgroundGray,
        contentWindowInsets = WindowInsets(0.dp) // <--- FIX 1: ESTO QUITA LA BARRA BLANCA DE ARRIBA
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = paddingValues.calculateBottomPadding()) // <--- FIX 2: Ajuste de padding para que el fondo suba
                .verticalScroll(rememberScrollState())
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(GreenUtm, GreenDark)
                        )
                    )
                    .statusBarsPadding() // <--- FIX 3: ESTO EVITA QUE EL TEXTO TAPÉ LOS ICONOS DE BATERÍA
                    .padding(24.dp)
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "SIGO MÓVIL",
                            color = Color.White.copy(alpha = 0.9f),
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                        IconButton(onClick = onLogoutClick) {
                            Icon(Icons.Default.ExitToApp, contentDescription = "Salir", tint = Color.White)
                        }
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                    Text(
                        text = "Hola, ${usuario.nombre.split(" ").firstOrNull() ?: "Alumno"}!",
                        color = Color.White,
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Bienvenido a SIGO ^.^",
                        color = Color.White.copy(alpha = 0.8f),
                        fontSize = 16.sp
                    )
                }
            }

            //Tarjetas
            Column(modifier = Modifier.padding(16.dp)) {

                //Tarjeta de promedio
                ElevatedCard(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp).fillMaxWidth(), // Rellena ancho para centrar
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Promedio General", color = Color.Gray, fontSize = 14.sp)
                        Text("9.2", fontSize = 56.sp, color = GreenUtm, fontWeight = FontWeight.ExtraBold)
                        Text(
                            "TSU en Tecnologías de la Información",
                            color = Color.Gray,
                            fontSize = 12.sp,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                            modifier = Modifier.fillMaxWidth() // Asegura que el texto ocupe todo el ancho para centrarse
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                //Datos del alumnop
                Text(
                    "Información Personal",
                    fontWeight = FontWeight.Bold,
                    color = GreenDark,
                    modifier = Modifier.padding(start = 8.dp, bottom = 8.dp)
                )

                ElevatedCard(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(2.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        FilaDato(titulo = "Estatus", valor = usuario.estatusTexto, esDestacado = true)
                        Divider(modifier = Modifier.padding(vertical = 12.dp), color = Color.LightGray.copy(alpha = 0.5f))

                        FilaDato(titulo = "Nombre", valor = usuario.nombre)
                        FilaDato(titulo = "Matrícula", valor = usuario.matricula)
                        FilaDato(titulo = "Correo Personal", valor = usuario.correo)
                        FilaDato(titulo = "Fecha de registro al sistema", valor = usuario.fechaRegistro)
                    }
                }
            }
        }
    }
}

@Composable
fun FilaDato(titulo: String, valor: String, esDestacado: Boolean = false) {
    Column(modifier = Modifier.padding(vertical = 6.dp)) {
        Text(text = titulo.uppercase(), fontSize = 10.sp, color = Color.Gray, fontWeight = FontWeight.SemiBold)
        Text(
            text = valor,
            fontSize = 16.sp,
            fontWeight = if (esDestacado) FontWeight.Bold else FontWeight.Normal,
            color = if (esDestacado) GreenUtm else Color.DarkGray
        )
    }
}

@Composable
fun BottomNavBar() {
    NavigationBar(containerColor = Color.White, tonalElevation = 8.dp) {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, contentDescription = null) },
            label = { Text("Inicio") },
            selected = true,
            onClick = { },
            colors = NavigationBarItemDefaults.colors(selectedIconColor = GreenUtm, indicatorColor = GreenUtm.copy(alpha = 0.1f))
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Person, contentDescription = null) },
            label = { Text("Perfil") },
            selected = false,
            onClick = { },
            colors = NavigationBarItemDefaults.colors(selectedIconColor = GreenUtm, indicatorColor = GreenUtm.copy(alpha = 0.1f))
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.List, contentDescription = null) },
            label = { Text("Materias") },
            selected = false,
            onClick = { },
            colors = NavigationBarItemDefaults.colors(selectedIconColor = GreenUtm, indicatorColor = GreenUtm.copy(alpha = 0.1f))
        )
    }
}