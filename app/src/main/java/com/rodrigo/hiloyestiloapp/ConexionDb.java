package com.rodrigo.hiloyestiloapp;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class ConexionDb extends SQLiteOpenHelper {

    public ConexionDb(@Nullable Context context) {
        super(context, Constantes.DB_NAME, null, Constantes.DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(Constantes.TABLA_PRODUCTOS);

        // Pre-insertar los datos iniciales del catálogo de hilos
        db.execSQL("INSERT INTO PRODUCTOS (empresa_id, nombre, categoria, descripcion, detalles, precio) " +
                "VALUES (1, 'Algodón', 'Hilos', 'Hilo natural de algodón de alta calidad', 'Resistente y suave para confección general', 15000.0)");

        db.execSQL("INSERT INTO PRODUCTOS (empresa_id, nombre, categoria, descripcion, detalles, precio) " +
                "VALUES (1, 'Poliéster', 'Hilos', 'Hilo sintético de poliéster reforzado', 'Alta tenacidad para máquinas industriales', 12000.0)");

        db.execSQL("INSERT INTO PRODUCTOS (empresa_id, nombre, categoria, descripcion, detalles, precio) " +
                "VALUES (1, 'Nylon', 'Hilos', 'Hilo elástico de nylon transparente', 'Especial para costuras invisibles y elásticas', 18000.0)");

        db.execSQL("INSERT INTO PRODUCTOS (empresa_id, nombre, categoria, descripcion, detalles, precio) " +
                "VALUES (1, 'Seda', 'Hilos', 'Hilo suave de seda natural con brillo', 'Acabado de lujo para bordados y vestidos', 25000.0)");

        db.execSQL("INSERT INTO PRODUCTOS (empresa_id, nombre, categoria, descripcion, detalles, precio) " +
                "VALUES (1, 'Lana', 'Hilos', 'Hilo o estambre de lana tejida', 'Cálido y suave para prendas de invierno', 20000.0)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS PRODUCTOS");
        onCreate(db);
    }
}
