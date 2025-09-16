package com.example.aplicacionde_tdam

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle

import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.example.aplicacionde_tdam.databinding.ActivityMapsBinding

class MapsActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var mMap: GoogleMap
    private lateinit var binding: ActivityMapsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMapsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Obtain the SupportMapFragment and get notified when the map is ready to be used.
        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)
    }

    /**
     * Manipulates the map once available.
     * This callback is triggered when the map is ready to be used.
     * This is where we can add markers or lines, add listeners or move the camera. In this case,
     * we just add a marker near Sydney, Australia.
     * If Google Play services is not installed on the device, the user will be prompted to install
     * it inside the SupportMapFragment. This method will only be triggered once the user has
     * installed Google Play services and returned to the app.
     */

    override fun onMapReady(googleMap: GoogleMap) {
        mMap = googleMap

        val sydney = LatLng(-34.0, 151.0)
        mMap.addMarker(MarkerOptions().position(sydney).title("Marcador inicial"))
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(sydney, 5f))

        mMap.setOnMapClickListener { latLng ->
            // Limpiar marcadores anteriores
            mMap.clear()

            // Agregar nuevo marcador en la posición seleccionada
            mMap.addMarker(MarkerOptions().position(latLng).title("Ubicación seleccionada"))

            // Opcional: mover la cámara al punto seleccionado
            mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(latLng, 10f))

            // Enviar coordenadas de vuelta a MainActivity
            val intent = intent
            intent.putExtra("lat", latLng.latitude)
            intent.putExtra("lng", latLng.longitude)
            setResult(RESULT_OK, intent)
            finish() // Cierra MapsActivity y vuelve a MainActivity
            
        }

    }
}