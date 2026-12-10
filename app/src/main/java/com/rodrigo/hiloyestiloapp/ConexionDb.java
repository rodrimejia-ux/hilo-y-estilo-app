package com.rodrigo.hiloyestiloapp;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class ConexionDb extends SQLiteOpenHelper {
    public ConexionDb(@Nullable Context context) {
        super(context, Constantes.DB_NAME, null, Constantes.DB_VERSION);
        if (context != null) {
            context.deleteDatabase("hilo_y_estilo_contacto.db");
        }
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(Constantes.TABLA_USUARIOS);
        db.execSQL(Constantes.TABLA_EMPRESAS);
        db.execSQL(Constantes.TABLA_INSUMOS);
        db.execSQL(Constantes.TABLA_CARRITO);
        db.execSQL(Constantes.TABLA_VENTAS);
        db.execSQL(Constantes.TABLA_ENVIOS);
        db.execSQL(Constantes.TABLA_PEDIDOS_ACCESORIOS);
        db.execSQL(Constantes.TABLA_CONTACTOS);
        db.execSQL(Constantes.TABLA_MENSAJES_CONTACTO);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS mensajes_contacto");
        db.execSQL("DROP TABLE IF EXISTS contactos");
        db.execSQL("DROP TABLE IF EXISTS pedidos_accesorios");
        db.execSQL("DROP TABLE IF EXISTS envios");
        db.execSQL("DROP TABLE IF EXISTS ventas");
        db.execSQL("DROP TABLE IF EXISTS carrito");
        db.execSQL("DROP TABLE IF EXISTS insumos");
        db.execSQL("DROP TABLE IF EXISTS empresas");
        db.execSQL("DROP TABLE IF EXISTS usuarios");
        onCreate(db);
    }
}