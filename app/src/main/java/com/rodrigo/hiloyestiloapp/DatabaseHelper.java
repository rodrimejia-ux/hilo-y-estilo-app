package com.rodrigo.hiloyestiloapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "hilo_y_estilo.db";
    private static final int DATABASE_VERSION = 1;

    // Nombre de la tabla de productos
    public static final String TABLA_PRODUCTOS = "productos";

    // Nombres de las columnas de la tabla productos
    public static final String COL_ID = "id";
    public static final String COL_EMPRESA_ID = "empresa_id";
    public static final String COL_NOMBRE = "nombre";
    public static final String COL_CATEGORIA = "categoria";
    public static final String COL_DESCRIPCION = "descripcion";
    public static final String COL_DETALLES = "detalles";
    public static final String COL_PRECIO = "precio";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Sentencia SQL para crear la tabla de productos
        String CREATE_TABLA_PRODUCTOS = "CREATE TABLE " + TABLA_PRODUCTOS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_EMPRESA_ID + " INTEGER, " +
                COL_NOMBRE + " TEXT, " +
                COL_CATEGORIA + " TEXT, " +
                COL_DESCRIPCION + " TEXT, " +
                COL_DETALLES + " TEXT, " +
                COL_PRECIO + " REAL" +
                ");";

        db.execSQL(CREATE_TABLA_PRODUCTOS);

        // Pre-cargar productos iniciales del catálogo de hilos
        insertarProductoInicial(db, 1, "Algodón", "Hilos", "Hilo natural de algodón de alta calidad", "Resistente y ideal para confección general", 15000.0);
        insertarProductoInicial(db, 1, "Poliéster", "Hilos", "Hilo sintético de poliéster reforzado", "Alta tenacidad para máquinas industriales", 12000.0);
        insertarProductoInicial(db, 1, "Nylon", "Hilos", "Hilo elástico de nylon transparente", "Especial para costuras invisibles y elásticas", 18000.0);
        insertarProductoInicial(db, 1, "Seda", "Hilos", "Hilo suave de seda natural con brillo", "Acabado de lujo para bordados y vestidos", 25000.0);
        insertarProductoInicial(db, 1, "Lana", "Hilos", "Hilo o estambre de lana tejida", "Cálido y suave para prendas de invierno", 20000.0);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLA_PRODUCTOS);
        onCreate(db);
    }

    // Método auxiliar privado para insertar productos iniciales en onCreate
    private void insertarProductoInicial(SQLiteDatabase db, int empresaId, String nombre, String categoria, String descripcion, String detalles, double precio) {
        ContentValues values = new ContentValues();
        values.put(COL_EMPRESA_ID, empresaId);
        values.put(COL_NOMBRE, nombre);
        values.put(COL_CATEGORIA, categoria);
        values.put(COL_DESCRIPCION, descripcion);
        values.put(COL_DETALLES, detalles);
        values.put(COL_PRECIO, precio);
        db.insert(TABLA_PRODUCTOS, null, values);
    }

    // Método público para insertar un nuevo producto en la base de datos
    public boolean insertarProducto(int empresaId, String nombre, String categoria, String descripcion, String detalles, double precio) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_EMPRESA_ID, empresaId);
        values.put(COL_NOMBRE, nombre);
        values.put(COL_CATEGORIA, categoria);
        values.put(COL_DESCRIPCION, descripcion);
        values.put(COL_DETALLES, detalles);
        values.put(COL_PRECIO, precio);

        long resultado = db.insert(TABLA_PRODUCTOS, null, values);
        return resultado != -1;
    }

    // Método público para obtener los productos por categoría (ej: "Hilos")
    public Cursor obtenerProductosPorCategoria(String categoria) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLA_PRODUCTOS + " WHERE " + COL_CATEGORIA + " = ?", new String[]{categoria});
    }

    // Método público para obtener todos los productos del catálogo
    public Cursor obtenerTodosLosProductos() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLA_PRODUCTOS, null);
    }
}
