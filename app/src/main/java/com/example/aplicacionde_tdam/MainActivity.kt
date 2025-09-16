package com.example.aplicacionde_tdam

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.math.*

class MainActivity : AppCompatActivity() {

    companion object {
        private const val TAG = "MainActivity"
    }

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Referencias a vistas
        val etLat1 = findViewById<EditText>(R.id.etLat1)
        val etLon1 = findViewById<EditText>(R.id.etLon1)
        val etLat2 = findViewById<EditText>(R.id.etLat2)
        val etLon2 = findViewById<EditText>(R.id.etLon2)

        val tv1 = findViewById<TextView>(R.id.tv1)
        val tv2 = findViewById<TextView>(R.id.tv2)
        val button = findViewById<Button>(R.id.button)
        val btm = findViewById<Button>(R.id.button2)

        // Botón para ir a la pantalla de mapa
        btm.setOnClickListener {
            val intent = Intent(this, MapsActivity::class.java)
            startActivity(intent)
        }

        // Botón para calcular
        button.setOnClickListener {
            val lat1 = etLat1.text.toString().toDoubleOrNull()
            val lon1 = etLon1.text.toString().toDoubleOrNull()
            val lat2 = etLat2.text.toString().toDoubleOrNull()
            val lon2 = etLon2.text.toString().toDoubleOrNull()

            if (lat1 != null && lon1 != null && lat2 != null && lon2 != null) {
                val distancia = calcularDistancia(lat1, lon1, lat2, lon2)

                tv1.text = "Origen: ($lat1, $lon1)\nDestino: ($lat2, $lon2)"
                tv2.text = "Distancia: %.2f km".format(distancia)

                Log.d(TAG, "Distancia calculada: %.2f km".format(distancia))
            } else {
                tv1.text = " Ingresa todos los valores correctamente"
                tv2.text = ""
            }
        }
    }

    // Fórmula de Haversine para calcular la distancia en km
    private fun calcularDistancia(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
        val R = 6371.0 // Radio de la Tierra en km

        val dLat = Math.toRadians(lat2 - lat1)
        val dLon = Math.toRadians(lon2 - lon1)

        val a = sin(dLat / 2).pow(2.0) +
                cos(Math.toRadians(lat1)) * cos(Math.toRadians(lat2)) *
                sin(dLon / 2).pow(2.0)

        val c = 2 * atan2(sqrt(a), sqrt(1 - a))
        return R * c
    }
}
