package com.example.miperfil.model

data class ItemPerfil(
    val titulo: String,
    val descripcion: String,
    val emoji: String
)

data class ProfileModel(
    val nombre: String,
    val programa: String,
    val semestre: Int,
    val descripcion: String,
    val ciudad: String,
    val correo: String,
    val edad: Int,
    val hobbies: List<ItemPerfil>,
    val pasatiempos: List<ItemPerfil>,
    val deportes: List<ItemPerfil>,
    val intereses: List<ItemPerfil>
)