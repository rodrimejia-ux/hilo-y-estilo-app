package com.rodrigo.hiloyestiloapp.model;

public class Usuario {
    private long id;
    private String nombreCompleto;
    private String identificacion;
    private String correo;
    private String telefono;
    private String ciudad;
    private String contrasena;

    public Usuario(long id, String nombreCompleto, String identificacion, String correo,
                   String telefono, String ciudad, String contrasena) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.identificacion = identificacion;
        this.correo = correo;
        this.telefono = telefono;
        this.ciudad = ciudad;
        this.contrasena = contrasena;
    }

    public Usuario(String nombreCompleto, String identificacion, String correo,
                   String telefono, String ciudad, String contrasena) {
        this(-1, nombreCompleto, identificacion, correo, telefono, ciudad, contrasena);
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String identificacion) { this.identificacion = identificacion; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }
}
