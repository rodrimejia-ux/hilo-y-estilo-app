package com.rodrigo.hiloyestiloapp.model;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.rodrigo.hiloyestiloapp.Constantes;

import java.util.ArrayList;
import java.util.List;

public class ContactoDatabaseHelper extends SQLiteOpenHelper {

    public ContactoDatabaseHelper(Context context) {
        super(context, Constantes.DB_NAME, null, Constantes.DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(Constantes.TABLA_CONTACTOS);
        db.execSQL(Constantes.TABLA_MENSAJES_CONTACTO);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MENSAJES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CONTACTOS);
        onCreate(db);
    }

    public static final String TABLE_CONTACTOS = "contactos";
    public static final String COLUMN_CONTACTO_ID = "id";
    public static final String COLUMN_CONTACTO_NOMBRE = "nombre_completo";
    public static final String COLUMN_CONTACTO_CORREO = "correo";
    public static final String COLUMN_CONTACTO_TELEFONO = "telefono";
    public static final String COLUMN_CONTACTO_FECHA = "fecha_registro";

    public static final String TABLE_MENSAJES = "mensajes_contacto";
    public static final String COLUMN_MENSAJE_ID = "id";
    public static final String COLUMN_MENSAJE_CONTACTO_ID = "contacto_id";
    public static final String COLUMN_MENSAJE_ASUNTO = "asunto";
    public static final String COLUMN_MENSAJE_TIPO = "tipo_contacto";
    public static final String COLUMN_MENSAJE_TEXTO = "mensaje";
    public static final String COLUMN_MENSAJE_ESTADO = "estado";
    public static final String COLUMN_MENSAJE_FECHA = "fecha_envio";

    public long insertarContacto(Contacto contacto) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_CONTACTO_NOMBRE, contacto.getNombreCompleto());
        values.put(COLUMN_CONTACTO_CORREO, contacto.getCorreo());
        values.put(COLUMN_CONTACTO_TELEFONO, contacto.getTelefono());
        values.put(COLUMN_CONTACTO_FECHA, contacto.getFechaRegistro());

        long id = db.insert(TABLE_CONTACTOS, null, values);
        db.close();
        return id;
    }

    public long insertarMensaje(MensajeContacto mensaje) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_MENSAJE_CONTACTO_ID, mensaje.getContactoId());
        values.put(COLUMN_MENSAJE_ASUNTO, mensaje.getAsunto());
        values.put(COLUMN_MENSAJE_TIPO, mensaje.getTipoContacto());
        values.put(COLUMN_MENSAJE_TEXTO, mensaje.getMensaje());
        values.put(COLUMN_MENSAJE_ESTADO, mensaje.getEstado());
        values.put(COLUMN_MENSAJE_FECHA, mensaje.getFechaEnvio());

        long id = db.insert(TABLE_MENSAJES, null, values);
        db.close();
        return id;
    }

    public List<MensajeContacto> obtenerTodosLosMensajes() {
        List<MensajeContacto> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_MENSAJES + " ORDER BY " + COLUMN_MENSAJE_ID + " DESC", null);

        if (cursor.moveToFirst()) {
            do {
                long id = cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_MENSAJE_ID));
                long contactoId = cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_MENSAJE_CONTACTO_ID));
                String asunto = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MENSAJE_ASUNTO));
                String tipo = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MENSAJE_TIPO));
                String texto = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MENSAJE_TEXTO));
                String estado = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MENSAJE_ESTADO));
                String fecha = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MENSAJE_FECHA));

                lista.add(new MensajeContacto(id, contactoId, asunto, tipo, texto, estado, fecha));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }

    public int actualizarEstadoMensaje(long mensajeId, String nuevoEstado) {
        String query = "UPDATE " + TABLE_MENSAJES + " SET " + COLUMN_MENSAJE_ESTADO + " = ? WHERE " + COLUMN_MENSAJE_ID + " = ?";
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL(query, new Object[]{nuevoEstado, mensajeId});
        int rows = 1;
        db.close();
        return rows;
    }

    public int eliminarMensaje(long mensajeId) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(TABLE_MENSAJES, COLUMN_MENSAJE_ID + " = ?", new String[]{String.valueOf(mensajeId)});
        db.close();
        return rows;
    }
}