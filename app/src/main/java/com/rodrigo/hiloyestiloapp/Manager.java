package com.rodrigo.hiloyestiloapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.rodrigo.hiloyestiloapp.model.Usuario;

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

    public void close() {
        conexionDb.close();
    }

    /**
     * Inserta un usuario (comprador / cliente).
     *
     * @return el id generado, o -1 si falla (por ejemplo, correo duplicado).
     */
    public long insertUsuario(Usuario usuario) {
        openBdWrite();
        ContentValues values = new ContentValues();
        values.put("nombre_completo", usuario.getNombreCompleto());
        values.put("identificacion", usuario.getIdentificacion());
        values.put("correo", usuario.getCorreo());
        values.put("telefono", usuario.getTelefono());
        values.put("ciudad", usuario.getCiudad());
        values.put("contrasena", usuario.getContrasena());
        return db.insert(Constantes.TABLA_USUARIOS_NOMBRE, null, values);
    }

    public boolean existeCorreo(String correo) {
        openBdRead();
        try (Cursor cursor = db.rawQuery(
                "SELECT 1 FROM " + Constantes.TABLA_USUARIOS_NOMBRE + " WHERE correo = ? LIMIT 1",
                new String[]{correo})) {
            return cursor.moveToFirst();
        }
    }

    public long insertEmpresa(String nombre, String nit, String correo, String telefono, String direccion, String contrasena) {
        openBdWrite();
        ContentValues values = new ContentValues();
        values.put("nombre", nombre);
        values.put("nit", nit);
        values.put("correo", correo);
        values.put("telefono", telefono);
        values.put("direccion", direccion);
        values.put("contrasena", contrasena);
        return db.insert(Constantes.TABLA_EMPRESAS_NOMBRE, null, values);
    }

    public long insertInsumo(long empresaId, String nombre, String categoria, String descripcion, String detalles, double precio) {
        openBdWrite();
        ContentValues values = new ContentValues();
        values.put("empresa_id", empresaId);
        values.put("nombre", nombre);
        values.put("categoria", categoria);
        values.put("descripcion", descripcion);
        values.put("detalles", detalles);
        values.put("precio", precio);
        return db.insert(Constantes.TABLA_INSUMOS_NOMBRE, null, values);
    }

    public long insertEnvio(long usuarioId, String ciudad, String direccion, String tiempoEstimado, String estado) {
        openBdWrite();
        ContentValues values = new ContentValues();
        values.put("usuario_id", usuarioId);
        values.put("ciudad", ciudad);
        values.put("direccion", direccion);
        values.put("tiempo_estimado", tiempoEstimado);
        values.put("estado", estado);
        return db.insert(Constantes.TABLA_ENVIOS_NOMBRE, null, values);
    }

    public long insertVenta(long usuarioId, String fecha, double subtotal, double envio, double total, String estado) {
        openBdWrite();
        ContentValues values = new ContentValues();
        values.put("usuario_id", usuarioId);
        values.put("fecha", fecha);
        values.put("subtotal", subtotal);
        values.put("envio", envio);
        values.put("total", total);
        values.put("estado", estado);
        return db.insert(Constantes.TABLA_VENTAS_NOMBRE, null, values);
    }

    public long insertPedidoAccesorio(String nombre, String correo, String material, int cantidad) {
        openBdWrite();
        ContentValues values = new ContentValues();
        values.put("nombre", nombre);
        values.put("correo", correo);
        values.put("material", material);
        values.put("cantidad", cantidad);
        return db.insert(Constantes.TABLA_PEDIDOS_ACCESORIOS_NOMBRE, null, values);
    }
}
