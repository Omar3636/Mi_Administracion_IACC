package com.example.omar_alvarado_20251201.entidades

import java.util.Date

data class Visita(
    var id: Long = 0,
    var nombre: String = "",
    var apellido: String = "",
    var rut: String = "",
    var departamento: String = "",
    var fechaHoraIngreso: Date = Date(),
    var fechaHoraSalida: Date? = null
)
