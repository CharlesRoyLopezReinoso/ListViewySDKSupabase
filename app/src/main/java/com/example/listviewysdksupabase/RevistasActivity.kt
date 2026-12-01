package com.example.listviewysdksupabase

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class RevistasActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista_uteq)

        findViewById<ImageView>(R.id.ivHeaderNoticias).visibility = View.GONE
        findViewById<LinearLayout>(R.id.layoutHeaderYoutube).visibility = View.VISIBLE
        val listView = findViewById<ListView>(R.id.lvDatos)

        lifecycleScope.launch {
            try {
                val revistas = SupabaseManager.obtenerRevistas()
                listView.adapter = RevistaAdapter(this@RevistasActivity, revistas)
            } catch (e: Exception) {
                Toast.makeText(this@RevistasActivity, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }
}