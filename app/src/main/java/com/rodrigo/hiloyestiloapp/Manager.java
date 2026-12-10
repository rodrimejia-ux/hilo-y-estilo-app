package com.rodrigo.hiloyestiloapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

public class Manager {
    ConexionDb conexionDb;
    SQLiteDatabase db;

    public Manager(Context context) {
        conexionDb = new ConexionDb(context);
    }

    public void openBdWrite() {
        db = conexionDb.getWritableDatabase();
    }

    public void openBdRead() {
        db = conexionDb.getReadableDatabase();
    }

    public long insertUsuario(String nombre, String identificacion, String correo, String telefono, String ciudad, String contrasena) {
        openBdWrite();
        ContentValues values = new ContentValues();
        values.put("nombre_completo", nombre);
        values.put("identificacion", identificacion);
        values.put("correo", correo);
        values.put("telefono", telefono);
        values.put("ciudad", ciudad);
        values.put("contrasena", contrasena);
        return db.insert("usuarios", null, values);
    }

    public long insertEmpresa(String nombreEmpresa, String nit, String correo, String telefono, String direccion, String contrasena) {
        openBdWrite();
        ContentValues values = new ContentValues();
        values.put("nombre_empresa", nombreEmpresa);
        values.put("nit", nit);
        values.put("correo", correo);
        values.put("telefono", telefono);
        values.put("direccion", direccion);
        values.put("contrasena", contrasena);
        return db.insert("empresas", null, values);
    }

    public long insertInsumo(int empresaId, String nombre, String categoria, String descripcion, String detalles, double precio) {
        openBdWrite();
        ContentValues values = new ContentValues();
        values.put("empresa_id", empresaId);
        values.put("nombre", nombre);
        values.put("categoria", categoria);
        values.put("descripcion", descripcion);
        values.put("detalles", detalles);
        values.put("precio", precio);
        return db.insert("insumos", null, values);
    }

    public long insertVenta(int usuarioId, String fecha, double subtotal, double costoEnvio, double total, String estado) {
        openBdWrite();
        ContentValues values = new ContentValues();
        values.put("usuario_id", usuarioId);
        values.put("fecha", fecha);
        values.put("subtotal_productos", subtotal);
        values.put("costo_envio", costoEnvio);
        values.put("total_pagar", total);
        values.put("estado", estado);
        return db.insert("ventas", null, values);
    }

    public long insertEnvio(int ventaId, String ciudadDestino, String direccionEntrega, String tiempoEstimado, String estadoEnvio) {
        openBdWrite();
        ContentValues values = new ContentValues();
        values.put("venta_id", ventaId);
        values.put("ciudad_destino", ciudadDestino);
        values.put("direccion_entrega", direccionEntrega);
        values.put("tiempo_estimado", tiempoEstimado);
        values.put("estado_envio", estadoEnvio);
        return db.insert("envios", null, values);
    }

    public long insertPedidoAccesorio(String nombreCliente, String correo, String material, int cantidad) {
        openBdWrite();
        ContentValues values = new ContentValues();
        values.put("nombre_cliente", nombreCliente);
        values.put("correo", correo);
        values.put("material", material);
        values.put("cantidad", cantidad);
        return db.insert("pedidos_accesorios", null, values);
    }
}