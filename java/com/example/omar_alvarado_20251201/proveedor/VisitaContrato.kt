package com.example.omar_alvarado_20251201.proveedor

import android.provider.BaseColumns

object VisitaContrato : BaseColumns {
    @JvmField
    var NOMBRE_TABLA = "t_visita"
    @JvmField
    var CONTENT_URI = "content://"+ BaseDeDatosAplicacion.AUTHORITY + "/" + NOMBRE_TABLA
    @JvmField
    var ID = "id"
    @JvmField
    var NOMBRE = "nombre"
    @JvmField
    var APELLIDO = "apellido"
    @JvmField
    var RUT = "rut"
    @JvmField
    var DEPARTAMENTO = "departamento"
    @JvmField
    var FECHA_HORA_INGRESO = "fechaHoraIngreso"
    @JvmField
    var FECHA_HORA_SALIDA = "fechaHoraSalida"
}