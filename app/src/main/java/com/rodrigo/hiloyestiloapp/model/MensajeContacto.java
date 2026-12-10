package com.rodrigo.hiloyestiloapp.model;

public class MensajeContacto {
    private long id;
    private long contactoId;
    private String asunto;
    private String tipoContacto;
    private String mensaje;
    private String estado;
    private String fechaEnvio;

    public MensajeContacto(long id, long contactoId, String asunto, String tipoContacto, String mensaje, String estado, String fechaEnvio) {
        this.id = id;
        this.contactoId = contactoId;
        this.asunto = asunto;
        this.tipoContacto = tipoContacto;
        this.mensaje = mensaje;
        this.estado = estado;
        this.fechaEnvio = fechaEnvio;
    }

    public MensajeContacto(long contactoId, String asunto, String tipoContacto, String mensaje, String estado, String fechaEnvio) {
        this.id = -1;
        this.contactoId = contactoId;
        this.asunto = asunto;
        this.tipoContacto = tipoContacto;
        this.mensaje = mensaje;
        this.estado = estado;
        this.fechaEnvio = fechaEnvio;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getContactoId() { return contactoId; }
    public void setContactoId(long contactoId) { this.contactoId = contactoId; }

    public String getAsunto() { return asunto; }
    public void setAsunto(String asunto) { this.asunto = asunto; }

    public String getTipoContacto() { return tipoContacto; }
    public void setTipoContacto(String tipoContacto) { this.tipoContacto = tipoContacto; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getFechaEnvio() { return fechaEnvio; }
    public void setFechaEnvio(String fechaEnvio) { this.fechaEnvio = fechaEnvio; }
}
