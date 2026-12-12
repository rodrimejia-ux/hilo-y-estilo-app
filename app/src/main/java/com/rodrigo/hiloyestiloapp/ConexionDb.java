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
        db.execSQL(Constantes.TABLA_USUARIOS);
        db.execSQL(Constantes.TABLA_EMPRESAS);
        db.execSQL(Constantes.TABLA_INSUMOS);
        db.execSQL(Constantes.TABLA_ENVIOS);
        db.execSQL(Constantes.TABLA_VENTAS);
        db.execSQL(Constantes.TABLA_PEDIDOS_ACCESORIOS);
        db.execSQL(Constantes.TABLA_CONTACTOS);
        db.execSQL(Constantes.TABLA_MENSAJES_CONTACTO);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + Constantes.TABLA_MENSAJES_CONTACTO_NOMBRE);
        db.execSQL("DROP TABLE IF EXISTS " + Constantes.TABLA_CONTACTOS_NOMBRE);
        db.execSQL("DROP TABLE IF EXISTS " + Constantes.TABLA_PEDIDOS_ACCESORIOS_NOMBRE);
        db.execSQL("DROP TABLE IF EXISTS " + Constantes.TABLA_VENTAS_NOMBRE);
        db.execSQL("DROP TABLE IF EXISTS " + Constantes.TABLA_ENVIOS_NOMBRE);
        db.execSQL("DROP TABLE IF EXISTS " + Constantes.TABLA_INSUMOS_NOMBRE);
        db.execSQL("DROP TABLE IF EXISTS " + Constantes.TABLA_EMPRESAS_NOMBRE);
        db.execSQL("DROP TABLE IF EXISTS " + Constantes.TABLA_USUARIOS_NOMBRE);
        onCreate(db);
    }
}
