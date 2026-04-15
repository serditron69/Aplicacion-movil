package com.example.miperfil.screen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.miperfil.R
import com.example.miperfil.model.ItemPerfil
import com.example.miperfil.viewmodel.ProfileViewModel
import coil.request.CachePolicy
import okhttp3.CacheControl

val AzulOscuro = Color(0xFF1A237E)
val AzulMedio  = Color(0xFF3949AB)
val AzulClaro  = Color(0xFFE8EAF6)
val Blanco     = Color(0xFFFFFFFF)
val Gris       = Color(0xFFF5F5F5)

@Composable
fun MainScreen(vm: ProfileViewModel = viewModel()) {

    val perfil = vm.profile
    val mostrarExtra = vm.showExtra.value
    var tabSeleccionado by remember { mutableIntStateOf(0) }
    val tabs = listOf("Hobbies", "Pasatiempos", "Deportes", "Intereses")

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(Gris),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Header con gradiente y foto
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp)
                    .background(Brush.verticalGradient(listOf(AzulOscuro, AzulMedio))),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    // Foto con Coil, ic_no_image como fallback si la URL falla
                    AsyncImage(
                        model = ImageRequest.Builder(LocalContext.current)
                            .data("https://lh3.googleusercontent.com/d/1lZxwXiB67OGelp0qUcAy7rg9FoV7VuLP")
                            .crossfade(true)
                            .diskCachePolicy(CachePolicy.DISABLED)
                            .memoryCachePolicy(CachePolicy.DISABLED)
                            .build(),
                        contentDescription = "Foto de perfil",
                        contentScale = ContentScale.Crop,
                        placeholder = painterResource(R.drawable.ic_no_image),
                        error = painterResource(R.drawable.ic_no_image),
                        modifier = Modifier.size(110.dp).clip(CircleShape).background(Blanco, CircleShape)
                    )
                    Spacer(Modifier.height(12.dp))
                    Text(perfil.nombre, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Blanco)
                    Text(perfil.programa, fontSize = 14.sp, color = Color(0xFFBBDEFB))
                    Spacer(Modifier.height(4.dp))
                    Surface(shape = RoundedCornerShape(50), color = Color(0xFF1565C0)) {
                        Text("  Semestre ${perfil.semestre}  ", fontSize = 12.sp, color = Blanco,
                            modifier = Modifier.padding(vertical = 4.dp))
                    }
                }
            }
        }

        // Descripcion personal
        item {
            Spacer(Modifier.height(16.dp))
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Blanco),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Text(
                    text = "\"${perfil.descripcion}\"",
                    modifier = Modifier.padding(16.dp),
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center,
                    color = Color(0xFF424242),
                    fontWeight = FontWeight.Medium
                )
            }
        }

        // Boton mostrar/ocultar info personal
        item {
            Spacer(Modifier.height(12.dp))
            Button(
                onClick = { vm.toggleExtra() },
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(containerColor = AzulMedio),
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp).height(48.dp)
            ) {
                Text(
                    if (mostrarExtra) "Ocultar informacion" else "Ver informacion personal",
                    fontSize = 15.sp, fontWeight = FontWeight.SemiBold
                )
            }
        }

        // Info extra con animacion
        item {
            AnimatedVisibility(visible = mostrarExtra, enter = expandVertically(), exit = shrinkVertically()) {
                Card(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = AzulClaro),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        InfoRow(Icons.Default.LocationOn, "Ciudad", perfil.ciudad)
                        InfoRow(Icons.Default.Email,      "Correo", perfil.correo)
                        InfoRow(Icons.Default.Person,     "Edad",   "${perfil.edad} anos")
                    }
                }
            }
        }

        // Tabs de navegacion
        item {
            Spacer(Modifier.height(12.dp))
            PrimaryScrollableTabRow(
                selectedTabIndex = tabSeleccionado,
                containerColor = Blanco,
                contentColor = AzulMedio,
                edgePadding = 16.dp
            ) {
                tabs.forEachIndexed { index, titulo ->
                    Tab(
                        selected = tabSeleccionado == index,
                        onClick = { tabSeleccionado = index },
                        text = {
                            Text(titulo, fontSize = 13.sp,
                                fontWeight = if (tabSeleccionado == index) FontWeight.Bold else FontWeight.Normal)
                        }
                    )
                }
            }
            Spacer(Modifier.height(8.dp))
        }

        // Lista activa segun el tab
        val listaActiva = when (tabSeleccionado) {
            0 -> perfil.hobbies
            1 -> perfil.pasatiempos
            2 -> perfil.deportes
            else -> perfil.intereses
        }

        // Cada tab renderiza con estilo diferente
        items(listaActiva.size) { index ->
            when (tabSeleccionado) {
                0 -> HobbyItem(listaActiva[index])
                1 -> PasatiempoItem(listaActiva[index])
                2 -> DeporteItem(listaActiva[index])
                else -> InteresItem(listaActiva[index])
            }
        }

        // Footer al fondo
        item {
            Spacer(Modifier.height(180
                .dp))
            Text(
                "Universidad de Cundinamarca - ${perfil.programa}",
                fontSize = 11.sp,
                color = Color(0xFF9E9E9E),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }
    }
}


// Fila con icono de Material Icons
@Composable
fun InfoRow(icono: ImageVector, label: String, valor: String) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(icono, contentDescription = label, tint = AzulMedio, modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(10.dp))
        Text("$label: ", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = AzulOscuro)
        Text(valor, fontSize = 14.sp, color = Color(0xFF424242))
    }
}

// Hobbies: barra roja con emoji y descripcion
@Composable
fun HobbyItem(item: ItemPerfil) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Blanco),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Box(modifier = Modifier.width(6.dp).height(64.dp)
                .background(Brush.verticalGradient(listOf(Color(0xFFB71C1C), Color(0xFFEF9A9A)))))
            Row(modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically) {
                Text(item.emoji, fontSize = 24.sp)
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(item.titulo, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFF212121))
                    Text(item.descripcion, fontSize = 12.sp, color = Color(0xFF9E9E9E))
                }
            }
        }
    }
}

// Pasatiempos: barra morada con emoji y descripcion
@Composable
fun PasatiempoItem(item: ItemPerfil) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Blanco),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Box(modifier = Modifier.width(6.dp).height(64.dp)
                .background(Brush.verticalGradient(listOf(Color(0xFF7B1FA2), Color(0xFFCE93D8)))))
            Row(modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically) {
                Text(item.emoji, fontSize = 24.sp)
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(item.titulo, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFF7B1FA2))
                    Text(item.descripcion, fontSize = 12.sp, color = Color(0xFF9E9E9E))
                }
            }
        }
    }
}

// Deportes: barra verde con emoji y descripcion
@Composable
fun DeporteItem(item: ItemPerfil) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Blanco),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Box(modifier = Modifier.width(6.dp).height(64.dp)
                .background(Brush.verticalGradient(listOf(Color(0xFF1B5E20), Color(0xFFA5D6A7)))))
            Row(modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically) {
                Text(item.emoji, fontSize = 24.sp)
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(item.titulo, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1B5E20))
                    Text(item.descripcion, fontSize = 12.sp, color = Color(0xFF9E9E9E))
                }
            }
        }
    }
}

// Intereses: barra naranja con emoji y descripcion
@Composable
fun InteresItem(item: ItemPerfil) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Blanco),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Box(modifier = Modifier.width(6.dp).height(64.dp)
                .background(Brush.verticalGradient(listOf(Color(0xFFE65100), Color(0xFFFFCC80)))))
            Row(modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically) {
                Text(item.emoji, fontSize = 24.sp)
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(item.titulo, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFFE65100))
                    Text(item.descripcion, fontSize = 12.sp, color = Color(0xFF9E9E9E))
                }
            }
        }
    }
}