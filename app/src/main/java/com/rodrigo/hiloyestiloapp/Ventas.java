package com.rodrigo.hiloyestiloapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Ventas extends Barra {

    private EditText etTitular, etCorreoPago, etTarjeta;
    private Manager manager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ventas);

        setupNavSpinner();

        manager = new Manager(this);

        etTitular = findViewById(R.id.etTitular);
        etCorreoPago = findViewById(R.id.etCorreoPago);
        etTarjeta = findViewById(R.id.etTarjeta);
        Button btnConfirmarPago = findViewById(R.id.btnConfirmarPago);

        btnConfirmarPago.setOnClickListener(v -> confirmarPago());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void confirmarPago() {
        String titular = etTitular.getText().toString().trim();
        String correo = etCorreoPago.getText().toString().trim();
        String tarjeta = etTarjeta.getText().toString().trim();

        if (titular.isEmpty() || correo.isEmpty() || tarjeta.isEmpty()) {
            Toast.makeText(this, "Por favor completa los datos de pago", Toast.LENGTH_SHORT).show();
            return;
        }

        long resultado = manager.insertVenta(1, "2026-12-10", 78000.0, 12000.0, 90000.0, "PAGADO");
        if (resultado != -1) {
            Toast.makeText(this, "¡Pago registrado en ventas! ID: " + resultado, Toast.LENGTH_LONG).show();
            etTitular.setText("");
            etCorreoPago.setText("");
            etTarjeta.setText("");
        } else {
            Toast.makeText(this, "Error al registrar la venta en la BD", Toast.LENGTH_SHORT).show();
        }
    }
}