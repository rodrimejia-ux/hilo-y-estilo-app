package com.rodrigo.hiloyestiloapp.model;

/**
 * Representa un ítem de la tabla carrito.
 * usuario_id -> usuarios.id
 * insumo_id  -> insumos.id
 */
public class CarritoItem {

    private long id;
    private long usuarioId;
    private long insumoId;
    private String nombreInsumo;
    private int cantidad;
    private double subtotal;
    private double precioUnitario;

    public CarritoItem() {
    }

    public CarritoItem(long usuarioId, long insumoId, int cantidad, double subtotal) {
        this.usuarioId = usuarioId;
        this.insumoId = insumoId;
        this.cantidad = cantidad;
        this.subtotal = subtotal;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public long getInsumoId() {
        return insumoId;
    }

    public void setInsumoId(long insumoId) {
        this.insumoId = insumoId;
    }

    public String getNombreInsumo() {
        return nombreInsumo;
    }

    public void setNombreInsumo(String nombreInsumo) {
        this.nombreInsumo = nombreInsumo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }
}
