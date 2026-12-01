package com.example.listviewysdksupabase

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Noticia(
    val id: Long = 0,
    @SerialName("categoria") val categoria: String = "",
    @SerialName("titular") val titular: String = "",
    @SerialName("imagen_url") val imagenUrl: String = "",
    @SerialName("fecha_publicacion") val fechaPublicacion: String = "",
    @SerialName("enlace") val enlace: String = ""
)

@Serializable
data class VideoYoutube(
    val id: Long = 0,
    @SerialName("titulo") val titulo: String = "",
    @SerialName("imagen_url") val imagenUrl: String = "",
    @SerialName("fecha_publicacion") val fechaPublicacion: String = "",
    @SerialName("enlace") val enlace: String = ""
)

@Serializable
data class Revista(
    val id: Long = 0,
    @SerialName("titulo") val titulo: String = "Revista Mensual UTEQ",
    @SerialName("portada_url") val portadaUrl: String = "",
    @SerialName("anio") val anio: Int = 0,
    @SerialName("mes") val mes: Int = 0,
    @SerialName("enlace") val enlace: String = ""
)