package com.rodrigo.hiloyestiloapp;

public class Constantes {

    public static final String DB_NAME = "hilo_y_estilo.db";

    public static final int DB_VERSION = 1;

    public static final String TABLA_USUARIOS_NOMBRE = "usuarios";
    public static final String TABLA_EMPRESAS_NOMBRE = "empresas";
    public static final String TABLA_INSUMOS_NOMBRE = "insumos";
    public static final String TABLA_ENVIOS_NOMBRE = "envios";
    public static final String TABLA_VENTAS_NOMBRE = "ventas";
    public static final String TABLA_PEDIDOS_ACCESORIOS_NOMBRE = "pedidos_accesorios";
    public static final String TABLA_CONTACTOS_NOMBRE = "contactos";
    public static final String TABLA_MENSAJES_CONTACTO_NOMBRE = "mensajes_contacto";

    // Usuarios (compradores / clientes): navegan, compran y usan el carrito.
    public static final String TABLA_USUARIOS = "CREATE TABLE " + TABLA_USUARIOS_NOMBRE + " (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "nombre_completo TEXT, " +
            "identificacion TEXT, " +
            "correo TEXT UNIQUE, " +
            "telefono TEXT, " +
            "ciudad TEXT, " +
            "contrasena TEXT)";

    public static final String TABLA_EMPRESAS = "CREATE TABLE " + TABLA_EMPRESAS_NOMBRE + " (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "nombre TEXT, " +
            "nit TEXT UNIQUE, " +
            "correo TEXT, " +
            "telefono TEXT, " +
            "direccion TEXT, " +
            "contrasena TEXT)";

    public static final String TABLA_INSUMOS = "CREATE TABLE " + TABLA_INSUMOS_NOMBRE + " (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "empresa_id INTEGER, " +
            "nombre TEXT, " +
            "categoria TEXT, " +
            "descripcion TEXT, " +
            "detalles TEXT, " +
            "precio REAL)";

    public static final String TABLA_ENVIOS = "CREATE TABLE " + TABLA_ENVIOS_NOMBRE + " (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "usuario_id INTEGER, " +
            "ciudad TEXT, " +
            "direccion TEXT, " +
            "tiempo_estimado TEXT, " +
            "estado TEXT)";

    public static final String TABLA_VENTAS = "CREATE TABLE " + TABLA_VENTAS_NOMBRE + " (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "usuario_id INTEGER, " +
            "fecha TEXT, " +
            "subtotal REAL, " +
            "envio REAL, " +
            "total REAL, " +
            "estado TEXT)";

    public static final String TABLA_PEDIDOS_ACCESORIOS = "CREATE TABLE " + TABLA_PEDIDOS_ACCESORIOS_NOMBRE + " (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "nombre TEXT, " +
            "correo TEXT, " +
            "material TEXT, " +
            "cantidad INTEGER)";

    public static final String TABLA_CONTACTOS = "CREATE TABLE " + TABLA_CONTACTOS_NOMBRE + " (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "nombre_completo TEXT, " +
            "correo TEXT, " +
            "telefono TEXT, " +
            "fecha_registro TEXT)";

    public static final String TABLA_MENSAJES_CONTACTO = "CREATE TABLE " + TABLA_MENSAJES_CONTACTO_NOMBRE + " (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "contacto_id INTEGER, " +
            "asunto TEXT, " +
            "tipo_contacto TEXT, " +
            "mensaje TEXT, " +
            "estado TEXT, " +
            "fecha_envio TEXT)";
}
