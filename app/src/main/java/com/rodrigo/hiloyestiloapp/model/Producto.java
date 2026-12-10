package com.rodrigo.hiloyestiloapp.model;

public class Producto {
    private int id;
    private String empresa;
    private String nombre;
    private String descripcion;
    private String detalles;
    private String precio;

    public Producto() {
    }

    public Producto(String empresa, String nombre, String descripcion, String detalles, String precio) {
        this.empresa = empresa;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.detalles = detalles;
        this.precio = precio;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getEmpresa() { return empresa; }
    public void setEmpresa(String empresa) { this.empresa = empresa; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getDetalles() { return detalles; }
    public void setDetalles(String detalles) { this.detalles = detalles; }

    public String getPrecio() { return precio; }
    public void setPrecio(String precio) { this.precio = precio; }
}