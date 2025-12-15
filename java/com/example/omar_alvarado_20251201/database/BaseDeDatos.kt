package com.example.omar_alvarado_20251201.database

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteDatabase.CursorFactory
import android.database.sqlite.SQLiteOpenHelper

open class BaseDeDatos (context: Context?, nombre: String?, factory: CursorFactory?, version: Int)
    : SQLiteOpenHelper(context, nombre, factory, version) {
        override fun onCreate(BaseDatos: SQLiteDatabase) {
            BaseDatos.execSQL(
                "CREATE TABLE "+ NOMBRE_TABLA_V +
                        "(id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "nombre TEXT, " +
                        "apellido TEXT, " +
                        "rut TEXT, " +
                        "departamento TEXT, "+
                        "fechaHoraIngreso INTEGER NOT NULL, "+
                        "fechaHoraSalida INTEGER)"
            )
        }

    override fun onUpgrade(
        baseDatos: SQLiteDatabase?,
        versionAntigua: Int,
        versionNueva: Int
    ) {}

    companion object {
        private const val VERSION = 1
        const val NOMBRE_TABLA_V = "t_visitas"
        const val NOMBRE_BASE_DATOS = "GestionVisitas.db"
    }

}