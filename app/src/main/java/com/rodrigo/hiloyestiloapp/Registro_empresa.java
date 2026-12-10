package com.rodrigo.hiloyestiloapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Registro_empresa extends Barra {

    private EditText etNombreEmpresa, etNit, etCorreoEmpresa, etTelefonoEmpresa, etDireccionEmpresa, etPasswordEmpresa, etConfirmPasswordEmpresa;
    private Manager manager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registro_empresa);

        setupNavSpinner();

        manager = new Manager(this);

        etNombreEmpresa = findViewById(R.id.etNombreEmpresa);
        etNit = findViewById(R.id.etNit);
        etCorreoEmpresa = findViewById(R.id.etCorreoEmpresa);
        etTelefonoEmpresa = findViewById(R.id.etTelefonoEmpresa);
        etDireccionEmpresa = findViewById(R.id.etDireccionEmpresa);
        etPasswordEmpresa = findViewById(R.id.etPasswordEmpresa);
        etConfirmPasswordEmpresa = findViewById(R.id.etConfirmPasswordEmpresa);
        Button btnRegistrarEmpresa = findViewById(R.id.btnRegistrarEmpresa);

        btnRegistrarEmpresa.setOnClickListener(v -> registrarEmpresa());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void registrarEmpresa() {
        String nombre = etNombreEmpresa.getText().toString().trim();
        String nit = etNit.getText().toString().trim();
        String correo = etCorreoEmpresa.getText().toString().trim();
        String tel = etTelefonoEmpresa.getText().toString().trim();
        String dir = etDireccionEmpresa.getText().toString().trim();
        String pass = etPasswordEmpresa.getText().toString().trim();
        String confPass = etConfirmPasswordEmpresa.getText().toString().trim();

        if (nombre.isEmpty() || nit.isEmpty() || pass.isEmpty()) {
            Toast.makeText(this, "Por favor completa los campos obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!pass.equals(confPass)) {
            Toast.makeText(this, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show();
            return;
        }

        long resultado = manager.insertEmpresa(nombre, nit, correo, tel, dir, pass);
        if (resultado != -1) {
            Toast.makeText(this, "¡Empresa guardada en base de datos! ID: " + resultado, Toast.LENGTH_LONG).show();
            finish();
        } else {
            Toast.makeText(this, "Error al registrar empresa (¿NIT duplicado?)", Toast.LENGTH_LONG).show();
        }
    }
}