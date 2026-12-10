package com.rodrigo.hiloyestiloapp;

public class Constantes {

    public static String DB_NAME = "hilo_y_estilo.db";

    public static int DB_VERSION = 4;

    public static String TABLA_USUARIOS = "CREATE TABLE usuarios (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "nombre_completo TEXT, " +
            "identificacion TEXT, " +
            "correo TEXT UNIQUE, " +
            "telefono TEXT, " +
            "ciudad TEXT, " +
            "contrasena TEXT)";

    public static String TABLA_EMPRESAS = "CREATE TABLE empresas (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "nombre_empresa TEXT, " +
            "nit TEXT UNIQUE, " +
            "correo TEXT, " +
            "telefono TEXT, " +
            "direccion TEXT, " +
            "contrasena TEXT)";

    public static String TABLA_INSUMOS = "CREATE TABLE insumos (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "empresa_id INTEGER, " +
            "nombre TEXT, " +
            "categoria TEXT, " +
            "descripcion TEXT, " +
            "detalles TEXT, " +
            "precio REAL, " +
            "FOREIGN KEY(empresa_id) REFERENCES empresas(id))";

    public static String TABLA_CARRITO = "CREATE TABLE carrito (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "usuario_id INTEGER, " +
            "insumo_id INTEGER, " +
            "cantidad INTEGER, " +
            "subtotal REAL, " +
            "FOREIGN KEY(usuario_id) REFERENCES usuarios(id), " +
            "FOREIGN KEY(insumo_id) REFERENCES insumos(id))";

    public static String TABLA_VENTAS = "CREATE TABLE ventas (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "usuario_id INTEGER, " +
            "fecha TEXT, " +
            "subtotal_productos REAL, " +
            "costo_envio REAL, " +
            "total_pagar REAL, " +
            "estado TEXT, " +
            "FOREIGN KEY(usuario_id) REFERENCES usuarios(id))";

    public static String TABLA_ENVIOS = "CREATE TABLE envios (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "venta_id INTEGER, " +
            "ciudad_destino TEXT, " +
            "direccion_entrega TEXT, " +
            "tiempo_estimado TEXT, " +
            "estado_envio TEXT, " +
            "FOREIGN KEY(venta_id) REFERENCES ventas(id))";

    public static String TABLA_PEDIDOS_ACCESORIOS = "CREATE TABLE pedidos_accesorios (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "nombre_cliente TEXT, " +
            "correo TEXT, " +
            "material TEXT, " +
            "cantidad INTEGER)";

    public static String TABLA_CONTACTOS = "CREATE TABLE contactos (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "nombre_completo TEXT NOT NULL, " +
            "correo TEXT NOT NULL, " +
            "telefono TEXT, " +
            "fecha_registro TEXT NOT NULL)";

    public static String TABLA_MENSAJES_CONTACTO = "CREATE TABLE mensajes_contacto (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "contacto_id INTEGER NOT NULL, " +
            "asunto TEXT, " +
            "tipo_contacto TEXT, " +
            "mensaje TEXT NOT NULL, " +
            "estado TEXT NOT NULL DEFAULT 'PENDIENTE', " +
            "fecha_envio TEXT NOT NULL, " +
            "FOREIGN KEY(contacto_id) REFERENCES contactos(id) ON DELETE CASCADE)";
}