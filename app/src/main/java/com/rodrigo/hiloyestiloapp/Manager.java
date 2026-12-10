package com.rodrigo.hiloyestiloapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class Manager {

    private final ConexionDb conexionDb;
    private SQLiteDatabase db;

    public Manager(Context context) {
        conexionDb = new ConexionDb(context);
    }

    public void openBdWrite() {
        db = conexionDb.getWritableDatabase();
    }

    public void openBdRead() {
        db = conexionDb.getReadableDatabase();
    }

    public long insertProducto(Producto producto) {
        openBdWrite();
        ContentValues values = new ContentValues();
        values.put("empresa_id", producto.getEmpresaId());
        values.put("nombre", producto.getNombre());
        values.put("categoria", producto.getCategoria());
        values.put("descripcion", producto.getDescripcion());
        values.put("detalles", producto.getDetalles());
        values.put("precio", producto.getPrecio());

        return db.insert("PRODUCTOS", null, values);
    }

    public Cursor obtenerProductosPorCategoria(String categoria) {
        openBdRead();
        return db.rawQuery("SELECT * FROM PRODUCTOS WHERE categoria = ?", new String[]{categoria});
    }

    public Cursor obtenerTodosLosProductos() {
        openBdRead();
        return db.rawQuery("SELECT * FROM PRODUCTOS", null);
    }

    public Cursor obtenerUltimoProducto() {
        openBdRead();
        return db.rawQuery("SELECT * FROM PRODUCTOS ORDER BY id DESC LIMIT 1", null);
    }
}
