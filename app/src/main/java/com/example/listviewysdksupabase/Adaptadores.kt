package com.example.listviewysdksupabase

import android.content.Context
import android.content.Intent
import android.graphics.Paint
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import com.bumptech.glide.Glide

fun abrirEnlaceExterno(context: Context, url: String) {
    try {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url.trim()))
        context.startActivity(intent)
    } catch (e: Exception) {
        Toast.makeText(context, "No se pudo abrir el enlace", Toast.LENGTH_SHORT).show()
    }
}

class NoticiaAdapter(
    private val context: Context,
    private val lista: List<Noticia>
) : BaseAdapter() {

    override fun getCount(): Int = lista.size
    override fun getItem(position: Int): Any = lista[position]
    override fun getItemId(position: Int): Long = lista[position].id

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_noticia, parent, false)

        val item = lista[position]
        val tvCategoria = view.findViewById<TextView>(R.id.tvCategoria)
        val tvTitular = view.findViewById<TextView>(R.id.tvTitular)
        val ivPortada = view.findViewById<ImageView>(R.id.ivPortadaNoticia)
        val tvFecha = view.findViewById<TextView>(R.id.tvFechaNoticia)
        val tvEnlace = view.findViewById<TextView>(R.id.tvEnlaceNoticia)

        tvCategoria.text = item.categoria
        val colorCat = if (item.categoria.contains("Acad", ignoreCase = true)) {
            R.color.uteq_dorado
        } else {
            R.color.uteq_verde_principal
        }
        tvCategoria.setTextColor(ContextCompat.getColor(context, colorCat))

        tvTitular.text = item.titular
        tvFecha.text = "Publicada el: ${item.fechaPublicacion}"
        tvEnlace.text = item.enlace
        tvEnlace.paintFlags = tvEnlace.paintFlags or Paint.UNDERLINE_TEXT_FLAG

        Glide.with(context)
            .load(item.imagenUrl)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .into(ivPortada)

        tvEnlace.setOnClickListener { abrirEnlaceExterno(context, item.enlace) }

        return view
    }
}

class VideoAdapter(
    private val context: Context,
    private val lista: List<VideoYoutube>
) : BaseAdapter() {

    override fun getCount(): Int = lista.size
    override fun getItem(position: Int): Any = lista[position]
    override fun getItemId(position: Int): Long = lista[position].id

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_video, parent, false)

        val item = lista[position]
        val tvTitulo = view.findViewById<TextView>(R.id.tvTituloVideo)
        val ivPortada = view.findViewById<ImageView>(R.id.ivPortadaVideo)
        val tvFecha = view.findViewById<TextView>(R.id.tvFechaVideo)
        val tvEnlace = view.findViewById<TextView>(R.id.tvEnlaceVideo)

        tvTitulo.text = item.titulo
        tvFecha.text = "Publicado el: ${item.fechaPublicacion}"
        tvEnlace.text = item.enlace
        tvEnlace.paintFlags = tvEnlace.paintFlags or Paint.UNDERLINE_TEXT_FLAG

        Glide.with(context)
            .load(item.imagenUrl)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .into(ivPortada)

        val abrirVideo = View.OnClickListener { abrirEnlaceExterno(context, item.enlace) }
        ivPortada.setOnClickListener(abrirVideo)
        tvEnlace.setOnClickListener(abrirVideo)

        return view
    }
}

class RevistaAdapter(
    private val context: Context,
    private val lista: List<Revista>
) : BaseAdapter() {

    override fun getCount(): Int = lista.size
    override fun getItem(position: Int): Any = lista[position]
    override fun getItemId(position: Int): Long = lista[position].id

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_revista, parent, false)

        val item = lista[position]
        val ivPortada = view.findViewById<ImageView>(R.id.ivPortadaRevista)
        val tvTitulo = view.findViewById<TextView>(R.id.tvTituloRevista)
        val tvAnioMes = view.findViewById<TextView>(R.id.tvAnioMesRevista)
        val tvEnlace = view.findViewById<TextView>(R.id.tvEnlaceRevista)

        tvTitulo.text = item.titulo
        tvAnioMes.text = "Año: ${item.anio} Mes ${item.mes}"
        tvEnlace.text = item.enlace
        tvEnlace.paintFlags = tvEnlace.paintFlags or Paint.UNDERLINE_TEXT_FLAG

        Glide.with(context)
            .load(item.portadaUrl)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .into(ivPortada)

        tvEnlace.setOnClickListener { abrirEnlaceExterno(context, item.enlace) }

        return view
    }
}