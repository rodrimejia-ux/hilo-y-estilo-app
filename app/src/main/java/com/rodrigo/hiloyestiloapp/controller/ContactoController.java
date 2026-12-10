package com.rodrigo.hiloyestiloapp.controller;

import android.content.Context;
import android.text.TextUtils;
import android.util.Patterns;

import com.rodrigo.hiloyestiloapp.model.Contacto;
import com.rodrigo.hiloyestiloapp.model.ContactoDatabaseHelper;
import com.rodrigo.hiloyestiloapp.model.MensajeContacto;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ContactoController {

    private final ContactoDatabaseHelper dbHelper;

    public ContactoController(Context context) {
        this.dbHelper = new ContactoDatabaseHelper(context);
    }

    public boolean registrarSolicitudContacto(String nombre, String correo, String telefono, String asunto, String tipo, String mensajeTexto) {
        // Validaciones básicas de negocio
        if (TextUtils.isEmpty(nombre) || TextUtils.isEmpty(correo) || TextUtils.isEmpty(mensajeTexto)) {
            return false;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            return false;
        }

        String fechaActual = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());

        // 1. Crear o registrar el contacto
        Contacto contacto = new Contacto(nombre, correo, telefono != null ? telefono : "", fechaActual);
        long contactoId = dbHelper.insertarContacto(contacto);

        if (contactoId == -1) {
            return false;
        }

        // 2. Registrar el mensaje asociado al contacto
        MensajeContacto mensaje = new MensajeContacto(
                contactoId,
                asunto != null ? asunto : "Consulta General",
                tipo != null ? tipo : "Sugerencia",
                mensajeTexto,
                "PENDIENTE",
                fechaActual
        );

        long mensajeId = dbHelper.insertarMensaje(mensaje);
        return mensajeId != -1;
    }

    public List<MensajeContacto> obtenerMensajes() {
        return dbHelper.obtenerTodosLosMensajes();
    }

    public boolean cambiarEstadoMensaje(long mensajeId, String estado) {
        return dbHelper.actualizarEstadoMensaje(mensajeId, estado) > 0;
    }

    public boolean borrarMensaje(long mensajeId) {
        return dbHelper.eliminarMensaje(mensajeId) > 0;
    }
}
