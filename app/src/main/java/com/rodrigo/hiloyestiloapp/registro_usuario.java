package com.rodrigo.hiloyestiloapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class registro_usuario extends Barra {

    private EditText etNombre, etIdentificacion, etCorreo, etTelefono, etCiudad, etPassword, etConfirmPassword;
    private Manager manager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registro_usuario);

        setupNavSpinner();

        manager = new Manager(this);

        etNombre = findViewById(R.id.etNombre);
        etIdentificacion = findViewById(R.id.etIdentificacion);
        etCorreo = findViewById(R.id.etCorreo);
        etTelefono = findViewById(R.id.etTelefono);
        etCiudad = findViewById(R.id.etCiudad);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        Button btnRegistrar = findViewById(R.id.btnRegistrar);

        btnRegistrar.setOnClickListener(v -> registrarUsuario());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void registrarUsuario() {
        String nombre = etNombre.getText().toString().trim();
        String iden = etIdentificacion.getText().toString().trim();
        String correo = etCorreo.getText().toString().trim();
        String tel = etTelefono.getText().toString().trim();
        String ciudad = etCiudad.getText().toString().trim();
        String pass = etPassword.getText().toString().trim();
        String confPass = etConfirmPassword.getText().toString().trim();

        if (nombre.isEmpty() || correo.isEmpty() || pass.isEmpty()) {
            Toast.makeText(this, "Por favor completa los campos obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!pass.equals(confPass)) {
            Toast.makeText(this, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show();
            return;
        }

        long resultado = manager.insertUsuario(nombre, iden, correo, tel, ciudad, pass);
        if (resultado != -1) {
            Toast.makeText(this, "¡Usuario guardado en base de datos! ID: " + resultado, Toast.LENGTH_LONG).show();
            finish();
        } else {
            Toast.makeText(this, "Error al registrar usuario (¿Correo duplicado?)", Toast.LENGTH_LONG).show();
        }
    }
}