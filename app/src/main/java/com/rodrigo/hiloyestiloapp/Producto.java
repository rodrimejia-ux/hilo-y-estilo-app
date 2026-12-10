package com.rodrigo.hiloyestiloapp;

public class Producto {
    private int id;
    private int empresaId;
    private String nombre;
    private String categoria;
    private String descripcion;
    private String detalles;
    private double precio;

    public Producto() {
    }

    public Producto(int empresaId, String nombre, String categoria, String descripcion, String detalles, double precio) {
        this.empresaId = empresaId;
        this.nombre = nombre;
        this.categoria = categoria;
        this.descripcion = descripcion;
        this.detalles = detalles;
        this.precio = precio;
    }

    public Producto(int id, int empresaId, String nombre, String categoria, String descripcion, String detalles, double precio) {
        this.id = id;
        this.empresaId = empresaId;
        this.nombre = nombre;
        this.categoria = categoria;
        this.descripcion = descripcion;
        this.detalles = detalles;
        this.precio = precio;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getEmpresaId() {
        return empresaId;
    }

    public void setEmpresaId(int empresaId) {
        this.empresaId = empresaId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDetalles() {
        return detalles;
    }

    public void setDetalles(String detalles) {
        this.detalles = detalles;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}
