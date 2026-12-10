package com.rodrigo.hiloyestiloapp.model;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class ContactoDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "hilo_y_estilo_contacto.db";
    private static final int DATABASE_VERSION = 1;

    // Tabla Contactos
    public static final String TABLE_CONTACTOS = "contactos";
    public static final String COLUMN_CONTACTO_ID = "id";
    public static final String COLUMN_CONTACTO_NOMBRE = "nombre_completo";
    public static final String COLUMN_CONTACTO_CORREO = "correo";
    public static final String COLUMN_CONTACTO_TELEFONO = "telefono";
    public static final String COLUMN_CONTACTO_FECHA = "fecha_registro";

    // Tabla Mensajes de Contacto
    public static final String TABLE_MENSAJES = "mensajes_contacto";
    public static final String COLUMN_MENSAJE_ID = "id";
    public static final String COLUMN_MENSAJE_CONTACTO_ID = "contacto_id";
    public static final String COLUMN_MENSAJE_ASUNTO = "asunto";
    public static final String COLUMN_MENSAJE_TIPO = "tipo_contacto";
    public static final String COLUMN_MENSAJE_TEXTO = "mensaje";
    public static final String COLUMN_MENSAJE_ESTADO = "estado";
    public static final String COLUMN_MENSAJE_FECHA = "fecha_envio";

    private static final String SQL_CREATE_TABLE_CONTACTOS =
            "CREATE TABLE " + TABLE_CONTACTOS + " (" +
                    COLUMN_CONTACTO_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_CONTACTO_NOMBRE + " TEXT NOT NULL, " +
                    COLUMN_CONTACTO_CORREO + " TEXT NOT NULL, " +
                    COLUMN_CONTACTO_TELEFONO + " TEXT, " +
                    COLUMN_CONTACTO_FECHA + " TEXT NOT NULL);";

    private static final String SQL_CREATE_TABLE_MENSAJES =
            "CREATE TABLE " + TABLE_MENSAJES + " (" +
                    COLUMN_MENSAJE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_MENSAJE_CONTACTO_ID + " INTEGER NOT NULL, " +
                    COLUMN_MENSAJE_ASUNTO + " TEXT, " +
                    COLUMN_MENSAJE_TIPO + " TEXT, " +
                    COLUMN_MENSAJE_TEXTO + " TEXT NOT NULL, " +
                    COLUMN_MENSAJE_ESTADO + " TEXT NOT NULL DEFAULT 'PENDIENTE', " +
                    COLUMN_MENSAJE_FECHA + " TEXT NOT NULL, " +
                    "FOREIGN KEY(" + COLUMN_MENSAJE_CONTACTO_ID + ") REFERENCES " +
                    TABLE_CONTACTOS + "(" + COLUMN_CONTACTO_ID + ") ON DELETE CASCADE);";

    private static final String SQL_CREATE_INDEX_CONTACTO =
            "CREATE INDEX idx_mensaje_contacto ON " + TABLE_MENSAJES + "(" + COLUMN_MENSAJE_CONTACTO_ID + ");";

    public ContactoDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(SQL_CREATE_TABLE_CONTACTOS);
        db.execSQL(SQL_CREATE_TABLE_MENSAJES);
        db.execSQL(SQL_CREATE_INDEX_CONTACTO);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MENSAJES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CONTACTOS);
        onCreate(db);
    }

    // --- CRUD Operations (Model / DAO) ---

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
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_MENSAJE_ESTADO, nuevoEstado);

        int rows = db.update(TABLE_MENSAJES, values, COLUMN_MENSAJE_ID + " = ?", new String[]{String.valueOf(mensajeId)});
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
