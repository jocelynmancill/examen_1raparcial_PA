package com.example.examen_1raparcial

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.examen_1raparcial.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val listaContactos = ArrayList<Agenda>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Botón Agregar
        binding.btnAgregar.setOnClickListener {
            val nombre = binding.etNombre.text.toString().trim()
            val noControl = binding.etNoControl.text.toString().trim()

            if (nombre.isEmpty() || noControl.isEmpty()) {
                Toast.makeText(this, "Llena todos los campos", Toast.LENGTH_SHORT).show()
            } else {
                val contacto = Agenda(nombre, noControl)
                listaContactos.add(contacto)
                binding.tvContador.text = "Contactos: ${listaContactos.size}"

                // Limpiar campos
                binding.etNombre.text.clear()
                binding.etNoControl.text.clear()
            }
        }

        // Botón Ver Agenda
        binding.btnVerAgenda.setOnClickListener {
            if (listaContactos.isNotEmpty()) {
                val primerContacto = listaContactos[0]

                val intent = Intent(this, DetallesActivity::class.java)
                intent.putExtra("nombre", primerContacto.nombre)
                intent.putExtra("noControl", primerContacto.noControl)
                startActivity(intent)
            } else {
                Toast.makeText(this, "No hay contactos para mostrar", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
