package com.rodrigo.hiloyestiloapp.controller;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.rodrigo.hiloyestiloapp.model.Producto;
import com.rodrigo.hiloyestiloapp.model.Venta;

import java.util.ArrayList;
import java.util.List;

public class BaseDatosHelper extends SQLiteOpenHelper {

    private static final String NOMBRE_BD = "hilo_estilo.db";
    private static final int VERSION_BD = 2;

    // Tabla productos
    public static final String TABLA_PRODUCTOS = "productos";
    public static final String COL_ID = "id";
    public static final String COL_EMPRESA = "empresa";
    public static final String COL_NOMBRE = "nombre";
    public static final String COL_DESCRIPCION = "descripcion";
    public static final String COL_DETALLES = "detalles";
    public static final String COL_PRECIO = "precio";

    // Tabla ventas
    public static final String TABLA_VENTAS = "ventas";
    public static final String COL_VENTA_ID = "id";
    public static final String COL_TITULAR = "titular";
    public static final String COL_CORREO = "correo";
    public static final String COL_TARJETA = "tarjeta";
    public static final String COL_PRODUCTOS_VENTA = "productos";
    public static final String COL_TOTAL = "total";

    public BaseDatosHelper(Context context) {
        super(context, NOMBRE_BD, null, VERSION_BD);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sqlCrearProductos = "CREATE TABLE " + TABLA_PRODUCTOS + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_EMPRESA + " TEXT, "
                + COL_NOMBRE + " TEXT, "
                + COL_DESCRIPCION + " TEXT, "
                + COL_DETALLES + " TEXT, "
                + COL_PRECIO + " TEXT)";
        db.execSQL(sqlCrearProductos);

        String sqlCrearVentas = "CREATE TABLE " + TABLA_VENTAS + " ("
                + COL_VENTA_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_TITULAR + " TEXT, "
                + COL_CORREO + " TEXT, "
                + COL_TARJETA + " TEXT, "
                + COL_PRODUCTOS_VENTA + " TEXT, "
                + COL_TOTAL + " INTEGER)";
        db.execSQL(sqlCrearVentas);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLA_PRODUCTOS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLA_VENTAS);
        onCreate(db);
    }

    public long insertarProducto(Producto producto) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues valores = new ContentValues();
        valores.put(COL_EMPRESA, producto.getEmpresa());
        valores.put(COL_NOMBRE, producto.getNombre());
        valores.put(COL_DESCRIPCION, producto.getDescripcion());
        valores.put(COL_DETALLES, producto.getDetalles());
        valores.put(COL_PRECIO, producto.getPrecio());

        return db.insert(TABLA_PRODUCTOS, null, valores);
    }

    public List<Producto> obtenerTodosLosProductos() {
        List<Producto> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLA_PRODUCTOS + " ORDER BY " + COL_ID + " DESC", null);

        if (cursor.moveToFirst()) {
            do {
                Producto p = new Producto();
                p.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)));
                p.setEmpresa(cursor.getString(cursor.getColumnIndexOrThrow(COL_EMPRESA)));
                p.setNombre(cursor.getString(cursor.getColumnIndexOrThrow(COL_NOMBRE)));
                p.setDescripcion(cursor.getString(cursor.getColumnIndexOrThrow(COL_DESCRIPCION)));
                p.setDetalles(cursor.getString(cursor.getColumnIndexOrThrow(COL_DETALLES)));
                p.setPrecio(cursor.getString(cursor.getColumnIndexOrThrow(COL_PRECIO)));
                lista.add(p);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }

    public long insertarVenta(Venta venta) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues valores = new ContentValues();
        valores.put(COL_TITULAR, venta.getTitular());
        valores.put(COL_CORREO, venta.getCorreo());
        valores.put(COL_TARJETA, venta.getTarjeta());
        valores.put(COL_PRODUCTOS_VENTA, venta.getProductos());
        valores.put(COL_TOTAL, venta.getTotal());

        return db.insert(TABLA_VENTAS, null, valores);
    }

    public List<Venta> obtenerTodasLasVentas() {
        List<Venta> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLA_VENTAS + " ORDER BY " + COL_VENTA_ID + " DESC", null);

        if (cursor.moveToFirst()) {
            do {
                Venta v = new Venta();
                v.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COL_VENTA_ID)));
                v.setTitular(cursor.getString(cursor.getColumnIndexOrThrow(COL_TITULAR)));
                v.setCorreo(cursor.getString(cursor.getColumnIndexOrThrow(COL_CORREO)));
                v.setTarjeta(cursor.getString(cursor.getColumnIndexOrThrow(COL_TARJETA)));
                v.setProductos(cursor.getString(cursor.getColumnIndexOrThrow(COL_PRODUCTOS_VENTA)));
                v.setTotal(cursor.getInt(cursor.getColumnIndexOrThrow(COL_TOTAL)));
                lista.add(v);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }
}