package com.rodrigo.hiloyestiloapp;

import android.os.Bundle;
import android.util.Patterns;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.rodrigo.hiloyestiloapp.databinding.ActivityRegistroUsuarioBinding;
import com.rodrigo.hiloyestiloapp.model.Usuario;

import java.util.Locale;

public class registro_usuario extends Barra {

    private ActivityRegistroUsuarioBinding binding;
    private Manager manager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityRegistroUsuarioBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupNavSpinner();

        manager = new Manager(this);

        binding.btnRegistrar.setOnClickListener(v -> registrarUsuario());

        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void registrarUsuario() {
        String nombre = binding.etNombre.getText().toString().trim();
        String identificacion = binding.etIdentificacion.getText().toString().trim();
        String correo = binding.etCorreo.getText().toString().trim().toLowerCase(Locale.ROOT);
        String telefono = binding.etTelefono.getText().toString().trim();
        String ciudad = binding.etCiudad.getText().toString().trim();
        String contrasena = binding.etPassword.getText().toString().trim();
        String confirmacion = binding.etConfirmPassword.getText().toString().trim();

        if (nombre.isEmpty() || correo.isEmpty() || contrasena.isEmpty()) {
            Toast.makeText(this, "Por favor completa los campos obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            Toast.makeText(this, "El correo no es válido", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!contrasena.equals(confirmacion)) {
            Toast.makeText(this, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show();
            return;
        }

        if (manager.existeCorreo(correo)) {
            Toast.makeText(this, "Ya existe un usuario con ese correo", Toast.LENGTH_LONG).show();
            return;
        }

        Usuario usuario = new Usuario(nombre, identificacion, correo, telefono, ciudad, contrasena);
        long resultado = manager.insertUsuario(usuario);

        if (resultado != -1) {
            Toast.makeText(this, "Usuario registrado correctamente", Toast.LENGTH_LONG).show();
            finish();
        } else {
            Toast.makeText(this, "Error al registrar el usuario", Toast.LENGTH_LONG).show();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (manager != null) {
            manager.close();
        }
    }
}
