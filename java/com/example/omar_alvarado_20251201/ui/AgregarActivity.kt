package com.example.omar_alvarado_20251201.ui

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.omar_alvarado_20251201.R
import com.example.omar_alvarado_20251201.database.BaseDeDatos
import com.example.omar_alvarado_20251201.entidades.Visita
import com.example.omar_alvarado_20251201.repositorio.VisitaRepository

class AgregarActivity : AppCompatActivity() {
    var txtNombre: EditText? = null
    var txtApellido: EditText? = null
    var txtRut: EditText? = null
    var txtDepto: EditText? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_visitas)
        txtNombre = findViewById(R.id.iTXTNombre)
        txtApellido = findViewById(R.id.iTXTApellido)
        txtRut = findViewById(R.id.iTXTRut)
        txtDepto = findViewById(R.id.iTXTDepartamento)

        val btnAgregar = findViewById<Button>(R.id.btnAgregarVisita) as Button
        btnAgregar.setOnClickListener {
            registrarVisita()
        }
    }

    private fun registrarVisita() {
        val nombre = txtNombre!!.text.toString()
        val apellido = txtApellido!!.text.toString()
        val rut = txtRut!!.text.toString()
        val depto = txtDepto!!.text.toString()
        if (!nombre.isEmpty() && !apellido.isEmpty() && !rut.isEmpty() && !depto.isEmpty()) {
            val bdVisitas = VisitaRepository(this, BaseDeDatos.Companion.NOMBRE_BASE_DATOS, null, 1)
            val visita =
                Visita(nombre = nombre, apellido = apellido, rut = rut, departamento = depto)
            val id = bdVisitas.insertar(visita)
            if (id > 0)
                Toast.makeText(this, "Visita registrada correctamente", Toast.LENGTH_LONG).show()
            else
                Toast.makeText(this, "Error al registrar visita", Toast.LENGTH_LONG).show()
        }
        else
            Toast.makeText(this, "Debe llenar todos los campos", Toast.LENGTH_LONG).show()
    }
}