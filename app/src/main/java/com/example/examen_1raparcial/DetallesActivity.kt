package com.example.examen_1raparcial


import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.examen_1raparcial.databinding.ActivityDetallesBinding

class DetallesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetallesBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetallesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Recibir datos
        val nombre = intent.getStringExtra("nombre")
        val noControl = intent.getStringExtra("noControl")

        // Mostrar datos
        binding.tvNombreDetalle.text = "Nombre: $nombre"
        binding.tvNoControlDetalle.text = "No. Control: $noControl"

        // Regresar
        binding.btnRegresar.setOnClickListener {
            finish()
        }
    }
}
