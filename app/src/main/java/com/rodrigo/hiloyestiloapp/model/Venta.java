package com.rodrigo.hiloyestiloapp.model;

public class Venta {
    private int id;
    private String titular;
    private String correo;
    private String tarjeta;
    private String productos;
    private int total;

    public Venta() {
    }

    public Venta(String titular, String correo, String tarjeta, String productos, int total) {
        this.titular = titular;
        this.correo = correo;
        this.tarjeta = tarjeta;
        this.productos = productos;
        this.total = total;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTarjeta() {
        return tarjeta;
    }

    public void setTarjeta(String tarjeta) {
        this.tarjeta = tarjeta;
    }

    public String getProductos() {
        return productos;
    }

    public void setProductos(String productos) {
        this.productos = productos;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }
}