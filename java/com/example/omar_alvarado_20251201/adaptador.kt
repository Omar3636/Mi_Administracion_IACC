package com.example.omar_alvarado_20251201

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.widget.PopupMenu
import androidx.recyclerview.widget.RecyclerView
import com.example.omar_alvarado_20251201.entidades.Visita
import java.text.SimpleDateFormat
import java.util.Locale

class adaptador(var listaVisitas: ArrayList<Visita>, private val onOpcionClickListener: OnOpcionClickListener)
    : RecyclerView.Adapter<adaptador.VisitaViewHolder>() {
        interface OnOpcionClickListener {
            fun onMarcarSalidaClick(visita: Visita)
            fun onModificarSalidaClick(visita: Visita)
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VisitaViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.elementos_lista, null, false)
        return VisitaViewHolder(view)
    }

    override fun onBindViewHolder(holder: VisitaViewHolder, position: Int) {
        val visitaActual = listaVisitas[position]

        holder.viewNombre.text = visitaActual.nombre
        holder.viewApellido.text = visitaActual.apellido
        holder.viewRut.text = visitaActual.rut
        holder.viewDepartamento.text = visitaActual.departamento
        val formato = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
        holder.viewFechaHoraIngreso.text = formato.format(visitaActual.fechaHoraIngreso)
        if (visitaActual.fechaHoraSalida != null) {
            holder.viewFechaHoraSalida.text = formato.format(visitaActual.fechaHoraSalida!!)
        } else {
            holder.viewFechaHoraSalida.text = "Sin salida."
        }
        holder.btnMenu.setOnClickListener { view ->
            val popup = PopupMenu(view.context, view)
            popup.inflate(R.menu.menu_opciones_visita)
            val opcionModificar = popup.menu.findItem(R.id.opcion_modificar_salida)
            val opcionMarcar = popup.menu.findItem(R.id.opcion_marcar_salida)

            if (visitaActual.fechaHoraSalida != null) {
                opcionMarcar.isEnabled = false
                opcionModificar.isEnabled = true
            } else {
                opcionMarcar.isEnabled = true
                opcionModificar.isEnabled = false
            }

            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                R.id.opcion_marcar_salida -> {
                    onOpcionClickListener.onMarcarSalidaClick(visitaActual)
                    true
                }
                R.id.opcion_modificar_salida -> {
                    onOpcionClickListener.onModificarSalidaClick(visitaActual)
                    true
                }
                else -> false
                }
            }
            popup.show()
        }
    }

    override fun getItemCount(): Int {
        return listaVisitas.size
    }

    inner class VisitaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var viewNombre: TextView
        var viewApellido: TextView
        var viewRut: TextView
        var viewDepartamento: TextView
        var viewFechaHoraIngreso: TextView
        var viewFechaHoraSalida: TextView
        var btnMenu: ImageButton


        init {
            viewNombre = itemView.findViewById(R.id.nombre)
            viewApellido = itemView.findViewById(R.id.apellido)
            viewRut = itemView.findViewById(R.id.rut)
            viewDepartamento = itemView.findViewById(R.id.departamento)
            viewFechaHoraIngreso = itemView.findViewById(R.id.fechaHoraIngreso)
            viewFechaHoraSalida = itemView.findViewById(R.id.fechaHoraSalida)
            btnMenu = itemView.findViewById(R.id.btnMenu)
        }
    }
}