package com.example.omar_alvarado_20251201

import android.content.Intent
import android.os.Bundle
import java.util.Calendar
import android.widget.Button
import android.widget.Toast
import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.omar_alvarado_20251201.database.BaseDeDatos
import com.example.omar_alvarado_20251201.entidades.Visita
import com.example.omar_alvarado_20251201.repositorio.VisitaRepository
import com.example.omar_alvarado_20251201.ui.AgregarActivity

class MainActivity : AppCompatActivity(), adaptador.OnOpcionClickListener {

    private var listaArrVisitas: ArrayList<Visita> = ArrayList()
    private lateinit var miAdaptador: adaptador
    private lateinit var miRecyclerView: RecyclerView
    private lateinit var repositorio: VisitaRepository


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        repositorio = VisitaRepository(this, BaseDeDatos.NOMBRE_BASE_DATOS, null, 1)
        miRecyclerView = findViewById(R.id.listaRecyclerId)
        miRecyclerView.layoutManager = LinearLayoutManager(this)
        miAdaptador = adaptador(listaArrVisitas, this)
        miRecyclerView.adapter = miAdaptador

        actualizarLista()

        val agregarBtn = findViewById<Button>(R.id.button)
        agregarBtn.setOnClickListener {
            // Al accionar el boton levanta el intent para registrar 1 persona
            val intent = Intent(this@MainActivity, AgregarActivity::class.java)
            startActivity(intent)
        }
    }

    private fun actualizarLista() {
        listaArrVisitas = repositorio.visitas
        miAdaptador = adaptador(listaArrVisitas, this)
        miRecyclerView.adapter = miAdaptador
    }


    override fun onMarcarSalidaClick(visita: Visita) {
        AlertDialog.Builder(this).setTitle("Confirmar salida")
            .setMessage("¿Estás seguro de que quieres registrar la salida para ${visita.nombre} ${visita.apellido}?")
            .setPositiveButton("Sí") { dialog, wich ->
                repositorio.marcarSalida((visita.id))
                actualizarLista()
                Toast.makeText(this, "Salida registrada", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancelar", null).show()
    }

    override fun onModificarSalidaClick(visita: Visita) {
        val calendar = Calendar.getInstance()
        // Si ya hay una fecha, úsala como punto de partida. Si no, usa la actual.
        if (visita.fechaHoraSalida != null) {
            calendar.time = visita.fechaHoraSalida!!
        }

        // 3. Muestra el DatePickerDialog CORRECTO (del paquete android.app)
        DatePickerDialog(
            this,
            { _, year, month, dayOfMonth ->
                // Cuando el usuario elige una fecha, guarda los valores
                val fechaSeleccionada = Calendar.getInstance()
                fechaSeleccionada.set(Calendar.YEAR, year)
                fechaSeleccionada.set(Calendar.MONTH, month)
                fechaSeleccionada.set(Calendar.DAY_OF_MONTH, dayOfMonth)

                // 4. Muestra el TimePickerDialog CORRECTO (del paquete android.app)
                TimePickerDialog(
                    this,
                    { _, hourOfDay, minute ->
                        // Cuando elige la hora, actualiza el calendario
                        fechaSeleccionada.set(Calendar.HOUR_OF_DAY, hourOfDay)
                        fechaSeleccionada.set(Calendar.MINUTE, minute)

                        // 5. Llama al repositorio y actualiza la UI
                        repositorio.actualizarFechaSalida(visita.id, fechaSeleccionada.time)
                        actualizarLista()
                        Toast.makeText(this, "Fecha de salida actualizada", Toast.LENGTH_SHORT).show()
                    },
                    calendar.get(Calendar.HOUR_OF_DAY),
                    calendar.get(Calendar.MINUTE),
                    true // Para formato de 24 horas
                ).show()
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }


    override fun onResume() {
        super.onResume()
        actualizarLista()
    }
}