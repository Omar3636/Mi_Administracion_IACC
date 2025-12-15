package com.example.omar_alvarado_20251201.repositorio

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteDatabase.CursorFactory
import android.util.Log
import com.example.omar_alvarado_20251201.database.BaseDeDatos
import com.example.omar_alvarado_20251201.entidades.Visita
import java.util.Date

class VisitaRepository(var context: Context?, var nombre: String?, var factory: CursorFactory?, var version: Int) :
 BaseDeDatos(context, nombre, factory, version) {

    fun insertar(visita: Visita): Long {
        var id: Long = 0
        var bd: SQLiteDatabase? = null
        try {
            bd = this.writableDatabase
            val valores = ContentValues()
            valores.put("nombre", visita.nombre)
            valores.put("apellido", visita.apellido)
            valores.put("rut", visita.rut)
            valores.put("departamento", visita.departamento)
            valores.put("fechaHoraIngreso", visita.fechaHoraIngreso.time)

            id = bd.insert(NOMBRE_TABLA_V, null, valores)
        } catch (ex: Exception) {
                Log.e("VisitaRepository", "Error al insertar visita", ex)
        } finally {
            bd?.close()
        }
        return id
    }

    val visitas: ArrayList<Visita>
        get() {
            val bd = this.readableDatabase
            val listaVisitas = ArrayList<Visita>()
            val cursorVisita: Cursor
            cursorVisita = bd.rawQuery("SELECT * FROM $NOMBRE_TABLA_V", null)

            val idCol = cursorVisita.getColumnIndexOrThrow("id")
            val nombreCol = cursorVisita.getColumnIndexOrThrow("nombre")
            val apellidoCol = cursorVisita.getColumnIndexOrThrow("apellido")
            val rutCol = cursorVisita.getColumnIndexOrThrow("rut")
            val deptoCol = cursorVisita.getColumnIndexOrThrow("departamento")
            val ingresoCol = cursorVisita.getColumnIndexOrThrow("fechaHoraIngreso")
            val salidaCol = cursorVisita.getColumnIndexOrThrow("fechaHoraSalida")

            if (cursorVisita.moveToFirst()) {
                do {
                    val id = cursorVisita.getLong(idCol)
                    val nombre = cursorVisita.getString(nombreCol)
                    val apellido = cursorVisita.getString(apellidoCol)
                    val rut = cursorVisita.getString(rutCol)
                    val departamento = cursorVisita.getString(deptoCol)
                    val tiempoIngresoEnMilisegundos = cursorVisita.getLong(ingresoCol)
                    val fechaHoraIngreso = Date(tiempoIngresoEnMilisegundos)
                    val fechaHoraSalida: Date? = if (cursorVisita.isNull(salidaCol)) null
                    else Date(cursorVisita.getLong(salidaCol))

                    listaVisitas.add(Visita(id, nombre, apellido, rut, departamento, fechaHoraIngreso, fechaHoraSalida))
                } while (cursorVisita.moveToNext())
            }
            cursorVisita.close()
            bd.close()
            return listaVisitas
        }

    fun marcarSalida(idVisita: Long): Int {
        var registrosActualizados = 0
        var bd: SQLiteDatabase? = null
        try {
            bd = this.writableDatabase
            val fechaSalida = Date()

            val valores = ContentValues()
            valores.put("fechaHoraSalida", fechaSalida.time)

            registrosActualizados = bd.update(NOMBRE_TABLA_V, valores, "id=?",
                arrayOf(idVisita.toString()))
        } catch (ex: Exception) {
            Log.e("VisitaRepository", "Error al marcar salida", ex)
        } finally {
            bd?.close()
        }
        return registrosActualizados
    }

    fun actualizarFechaSalida(idVisita: Long, nuevaFecha: Date): Int {
        var registrosAfectados = 0
        var bd: SQLiteDatabase? = null
        try {
            bd = this.writableDatabase
            val valores = ContentValues()
            valores.put("fechaHoraSalida", nuevaFecha.time) // Usa la fecha proporcionada

            registrosAfectados = bd.update(
                NOMBRE_TABLA_V,
                valores,
                "id = ?",
                arrayOf(idVisita.toString())
            )
        } catch (ex: Exception) {
            Log.e("VisitaRepository", "Error al actualizar fecha de salida", ex)
        } finally {
            bd?.close()
        }
        return registrosAfectados
    }

}