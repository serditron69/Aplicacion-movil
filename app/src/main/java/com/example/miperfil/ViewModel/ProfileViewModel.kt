package com.example.miperfil.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.miperfil.model.ItemPerfil
import com.example.miperfil.model.ProfileModel

class ProfileViewModel : ViewModel() {

    val showExtra = mutableStateOf(false)

    fun toggleExtra() {
        showExtra.value = !showExtra.value
    }

    val profile = ProfileModel(
        nombre = "Tu Nombre",
        programa = "Ing. de Sistemas",
        semestre = 6,
        descripcion = "Estudiante apasionado por la tecnologia y el desarrollo de software",
        ciudad = "Bogota",
        correo = "tucorreo@ucundinamarca.edu.co",
        edad = 20,
        hobbies = listOf(
            ItemPerfil("Gaming", "FPS y RPG competitivo", "🎮"),
            ItemPerfil("Programacion", "Apps moviles y web", "💻"),
            ItemPerfil("Musica", "Rock y electronica", "🎧"),
            ItemPerfil("Anime", "Shonen y Sci-Fi", "📺")
        ),
        pasatiempos = listOf(
            ItemPerfil("Dibujo", "Bocetos digitales", "✏️"),
            ItemPerfil("Lectura", "Ciencia ficcion", "📚"),
            ItemPerfil("Cocina", "Recetas nuevas", "🍳"),
            ItemPerfil("Fotografia", "Paisajes urbanos", "📷")
        ),
        deportes = listOf(
            ItemPerfil("Futbol", "Delantero en equipo local", "⚽"),
            ItemPerfil("Natacion", "3 veces por semana", "🏊"),
            ItemPerfil("Ciclismo", "Rutas de montana", "🚴"),
            ItemPerfil("Gym", "Rutina de fuerza", "💪")
        ),
        intereses = listOf(
            ItemPerfil("Inteligencia Artificial", "Machine Learning", "🤖"),
            ItemPerfil("Ciberseguridad", "Ethical hacking", "🔐"),
            ItemPerfil("Astronomia", "Cosmologia y astrofisica", "🔭"),
            ItemPerfil("Emprendimiento", "Startups tech", "🚀")
        )
    )
}