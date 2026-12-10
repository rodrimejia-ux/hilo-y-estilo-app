package com.rodrigo.hiloyestiloapp;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Envios_nacionales extends Barra {

    private Spinner spinnerCiudad;
    private EditText etDireccion;
    private Manager manager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_envios_nacionales);

        setupNavSpinner();

        manager = new Manager(this);

        spinnerCiudad = findViewById(R.id.spinner_ciudad);
        etDireccion = findViewById(R.id.et_direccion);
        AppCompatButton btnUbicarCalcular = findViewById(R.id.btn_ubicar_calcular);

        btnUbicarCalcular.setOnClickListener(v -> calcularYRegistrarEnvio());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void calcularYRegistrarEnvio() {
        String ciudad = spinnerCiudad.getSelectedItem().toString();
        String direccion = etDireccion.getText().toString().trim();

        if (spinnerCiudad.getSelectedItemPosition() == 0 || direccion.isEmpty()) {
            Toast.makeText(this, "Selecciona una ciudad y escribe una dirección", Toast.LENGTH_SHORT).show();
            return;
        }

        long resultado = manager.insertEnvio(1, ciudad, direccion, "1 a 2 días hábiles", "EN PROCESO");
        if (resultado != -1) {
            Toast.makeText(this, "¡Envío calculado y guardado en BD! ID: " + resultado, Toast.LENGTH_LONG).show();
        } else {
            Toast.makeText(this, "Error al guardar el envío en la BD", Toast.LENGTH_SHORT).show();
        }
    }
}