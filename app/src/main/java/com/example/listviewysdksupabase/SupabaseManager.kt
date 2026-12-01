package com.example.listviewysdksupabase

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json
import java.net.HttpURLConnection
import java.net.URL

object SupabaseManager {

    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
    }

    private suspend fun consultarTabla(tabla: String, orden: String, limite: Int = 10): String {
        return withContext(Dispatchers.IO) {
            val baseUrl = BuildConfig.SUPABASE_URL.trimEnd('/')
            val apiKey = BuildConfig.SUPABASE_KEY.trim()

            if (baseUrl.isEmpty() || apiKey.isEmpty()) {
                throw IllegalStateException("Faltan SUPABASE_URL o SUPABASE_KEY en local.properties")
            }

            val endpoint = "$baseUrl/rest/v1/$tabla?select=*&order=$orden&limit=$limite"
            val connection = (URL(endpoint).openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"
                connectTimeout = 15000
                readTimeout = 15000
                setRequestProperty("apikey", apiKey)
                setRequestProperty("Authorization", "Bearer $apiKey")
                setRequestProperty("Accept", "application/json")
            }

            try {
                val code = connection.responseCode
                val stream = if (code in 200..299) connection.inputStream else connection.errorStream
                val body = stream?.bufferedReader()?.use { it.readText() } ?: ""
                if (code !in 200..299) {
                    throw RuntimeException("HTTP $code: $body")
                }
                body
            } finally {
                connection.disconnect()
            }
        }
    }

    suspend fun obtenerNoticias(): List<Noticia> {
        val raw = consultarTabla("noticias", "fecha_publicacion.desc", 10)
        return json.decodeFromString(raw)
    }

    suspend fun obtenerVideos(): List<VideoYoutube> {
        val raw = consultarTabla("videos_youtube", "fecha_publicacion.desc", 10)
        return json.decodeFromString(raw)
    }

    suspend fun obtenerRevistas(): List<Revista> {
        val raw = consultarTabla("revistas", "anio.desc,mes.desc", 10)
        return json.decodeFromString(raw)
    }
}