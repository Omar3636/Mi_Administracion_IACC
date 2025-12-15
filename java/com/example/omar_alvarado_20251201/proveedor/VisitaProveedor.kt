package com.example.omar_alvarado_20251201.proveedor

import android.content.ContentProvider
import android.content.ContentValues
import android.content.UriMatcher
import android.database.Cursor
import android.database.sqlite.SQLiteQueryBuilder
import android.net.Uri
import android.util.SparseArray
import com.example.omar_alvarado_20251201.database.BaseDeDatos

class VisitaProveedor : ContentProvider() {

    private val VISITAS_ONE_REG = 1
    private val VISITAS_ALL_REGS = 2

    private val uriMatcher: UriMatcher = UriMatcher(0)
    private val mimeTypes: SparseArray<String> = SparseArray()

    init {
        uriMatcher.addURI(BaseDeDatosAplicacion.AUTHORITY, VisitaContrato.NOMBRE_TABLA,
            VISITAS_ALL_REGS)

        uriMatcher.addURI(BaseDeDatosAplicacion.AUTHORITY, VisitaContrato.NOMBRE_TABLA + "/#",
            VISITAS_ONE_REG)

        mimeTypes.put(VISITAS_ALL_REGS, "vnd.android.cursor.dir/vnd." +
                VisitaContrato.CONTENT_URI)

        mimeTypes.put(VISITAS_ONE_REG, "vnd.android.cursor.item/vnd." +
                VisitaContrato.CONTENT_URI)
    }

    private lateinit var dbHelper: BaseDeDatos

    override fun delete(
        uri: Uri,
        selection: String?,
        selectionArgs: Array<out String?>?
    ): Int {
        // Implementar si se requiere agregar datos
        throw UnsupportedOperationException("Método no implementado")
    }

    override fun getType(uri: Uri): String? {
        return mimeTypes[uriMatcher.match(uri)]
    }

    override fun insert(
        uri: Uri,
        values: ContentValues?
    ): Uri? {
//        val preferencias: SharedPreferences = getSharedPreferences("Mis_Visitas_Preferencias", Context.MODE_PRIVATE)
//        val editor: SharedPreferences.Editor = preferencias.edit()
//        editor.putString("nombre", "Omar")
//        editor.putString("apellido", "Alvarado")
//        editor.commit()
        // Implementar si se requiere agregar datos

        throw UnsupportedOperationException("Método no implementado")
    }

    override fun onCreate(): Boolean {
        dbHelper = BaseDeDatos(context, BaseDeDatos.NOMBRE_BASE_DATOS, null, 1)
        return dbHelper != null
    }

    override fun query(
        uri: Uri,
        projection: Array<out String?>?,
        selection: String?,
        selectionArgs: Array<out String?>?,
        sortOrder: String?
    ): Cursor? {
        val qb = SQLiteQueryBuilder()
        val db = dbHelper!!.readableDatabase

        when (uriMatcher.match(uri)) {
            VISITAS_ALL_REGS, VISITAS_ONE_REG -> {
                qb.tables = VisitaContrato.NOMBRE_TABLA
            }
        }

        val cursor: Cursor? = qb.query(db, projection, selection, selectionArgs, null, null, sortOrder)
        cursor?.setNotificationUri(context?.contentResolver, uri)
        return cursor
    }

    override fun update(
        uri: Uri,
        values: ContentValues?,
        selection: String?,
        selectionArgs: Array<out String?>?
    ): Int {
        TODO("Not yet implemented")
    }
}