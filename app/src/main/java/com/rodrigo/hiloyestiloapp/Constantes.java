package com.rodrigo.hiloyestiloapp;

public class Constantes {

    public static String DB_NAME = "hilo_y_estilo.db";
    public static int DB_VERSION = 2;

    public static String TABLA_PRODUCTOS = "CREATE TABLE PRODUCTOS(" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "empresa_id INTEGER, " +
            "nombre TEXT, " +
            "categoria TEXT, " +
            "descripcion TEXT, " +
            "detalles TEXT, " +
            "precio REAL" +
            ")";
}
