package com.rodrigo.hiloyestiloapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.rodrigo.hiloyestiloapp.model.CarritoItem;

import java.util.ArrayList;
import java.util.List;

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

    // ==================== TABLA CARRITO ====================

    /**
     * Inserta un ítem en el carrito. Si el insumo ya está en el carrito del
     * usuario, suma la cantidad y recalcula el subtotal.
     *
     * @return id del ítem insertado/actualizado, o -1 si falla.
     */
    public long agregarAlCarrito(long usuarioId, long insumoId, int cantidad, double precioUnitario) {
        openBdWrite();

        Cursor cursor = db.rawQuery(
                "SELECT id, cantidad FROM carrito WHERE usuario_id = ? AND insumo_id = ? LIMIT 1",
                new String[]{String.valueOf(usuarioId), String.valueOf(insumoId)});

        if (cursor.moveToFirst()) {
            long id = cursor.getLong(0);
            int cantidadActual = cursor.getInt(1);
            cursor.close();

            int nuevaCantidad = cantidadActual + cantidad;
            ContentValues values = new ContentValues();
            values.put("cantidad", nuevaCantidad);
            values.put("subtotal", nuevaCantidad * precioUnitario);
            db.update("carrito", values, "id = ?", new String[]{String.valueOf(id)});
            return id;
        }
        cursor.close();

        ContentValues values = new ContentValues();
        values.put("usuario_id", usuarioId);
        values.put("insumo_id", insumoId);
        values.put("cantidad", cantidad);
        values.put("subtotal", cantidad * precioUnitario);
        return db.insert("carrito", null, values);
    }

    /**
     * Lista los ítems del carrito de un usuario, incluyendo nombre y precio
     * del insumo mediante LEFT JOIN con la tabla insumos.
     */
    public List<CarritoItem> listarCarrito(long usuarioId) {
        openBdRead();
        List<CarritoItem> lista = new ArrayList<>();

        Cursor cursor = db.rawQuery(
                "SELECT c.id, c.usuario_id, c.insumo_id, c.cantidad, c.subtotal, " +
                        "i.nombre, i.precio " +
                        "FROM carrito c LEFT JOIN insumos i ON i.id = c.insumo_id " +
                        "WHERE c.usuario_id = ? ORDER BY c.id ASC",
                new String[]{String.valueOf(usuarioId)});

        if (cursor.moveToFirst()) {
            do {
                CarritoItem item = new CarritoItem();
                item.setId(cursor.getLong(0));
                item.setUsuarioId(cursor.getLong(1));
                item.setInsumoId(cursor.getLong(2));
                item.setCantidad(cursor.getInt(3));
                item.setSubtotal(cursor.getDouble(4));

                String nombre = cursor.isNull(5) ? null : cursor.getString(5);
                if (nombre == null || nombre.trim().isEmpty()) {
                    nombre = "Producto #" + item.getInsumoId();
                }
                item.setNombreInsumo(nombre);

                double precio = cursor.isNull(6) ? 0 : cursor.getDouble(6);
                if (precio <= 0 && item.getCantidad() > 0) {
                    precio = item.getSubtotal() / item.getCantidad();
                }
                item.setPrecioUnitario(precio);

                lista.add(item);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }

    /**
     * Actualiza la cantidad de un ítem y recalcula su subtotal.
     */
    public int actualizarCantidadCarrito(long id, int cantidad, double precioUnitario) {
        openBdWrite();
        ContentValues values = new ContentValues();
        values.put("cantidad", cantidad);
        values.put("subtotal", cantidad * precioUnitario);
        return db.update("carrito", values, "id = ?", new String[]{String.valueOf(id)});
    }

    /**
     * Elimina un ítem del carrito por su id.
     */
    public int eliminarCarritoItem(long id) {
        openBdWrite();
        return db.delete("carrito", "id = ?", new String[]{String.valueOf(id)});
    }

    /**
     * Elimina todos los ítems del carrito de un usuario.
     */
    public int vaciarCarrito(long usuarioId) {
        openBdWrite();
        return db.delete("carrito", "usuario_id = ?", new String[]{String.valueOf(usuarioId)});
    }

    /**
     * Suma los subtotales del carrito de un usuario.
     */
    public double calcularTotalCarrito(long usuarioId) {
        openBdRead();
        Cursor cursor = db.rawQuery(
                "SELECT COALESCE(SUM(subtotal), 0) FROM carrito WHERE usuario_id = ?",
                new String[]{String.valueOf(usuarioId)});

        double total = 0;
        if (cursor.moveToFirst()) {
            total = cursor.getDouble(0);
        }
        cursor.close();
        return total;
    }

    /**
     * Devuelve el id de un insumo por nombre; si no existe, lo crea para que
     * el carrito pueda mostrarlo con nombre y precio.
     */
    public long obtenerOCrearInsumo(String nombre, String categoria, double precio) {
        openBdWrite();
        Cursor cursor = db.rawQuery(
                "SELECT id FROM insumos WHERE nombre = ? LIMIT 1",
                new String[]{nombre});

        if (cursor.moveToFirst()) {
            long id = cursor.getLong(0);
            cursor.close();
            return id;
        }
        cursor.close();
        return insertInsumo(1, nombre, categoria, "Producto de demostración", "", precio);
    }
}