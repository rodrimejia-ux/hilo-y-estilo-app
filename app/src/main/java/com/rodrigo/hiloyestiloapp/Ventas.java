package com.rodrigo.hiloyestiloapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.rodrigo.hiloyestiloapp.controller.BaseDatosHelper;
import com.rodrigo.hiloyestiloapp.model.Venta;

public class Ventas extends AppCompatActivity {

    Button btnAgregar1, btnAgregar2, btnConfirmarPago;
    TextView tvCarritoContenido, tvTotal;
    EditText etNombreTitular, etCorreoPago, etNumeroTarjeta;
    BaseDatosHelper dbHelper;

    int total = 0;
    String listaProductos = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ventas);

        dbHelper = new BaseDatosHelper(this);

        btnAgregar1 = findViewById(R.id.btnAgregar1);
        btnAgregar2 = findViewById(R.id.btnAgregar2);
        btnConfirmarPago = findViewById(R.id.btnConfirmarPago);
        tvCarritoContenido = findViewById(R.id.tvCarritoContenido);
        tvTotal = findViewById(R.id.tvTotal);

        etNombreTitular = findViewById(R.id.etNombreTitular);
        etCorreoPago = findViewById(R.id.etCorreoPago);
        etNumeroTarjeta = findViewById(R.id.etNumeroTarjeta);

        btnAgregar1.setOnClickListener(v -> {
            listaProductos += "• Material de Formación A ($45.000)\n";
            total += 45000;
            actualizarCarrito();
        });

        btnAgregar2.setOnClickListener(v -> {
            listaProductos += "• Kit de Herramientas B ($80.000)\n";
            total += 80000;
            actualizarCarrito();
        });

        btnConfirmarPago.setOnClickListener(v -> {
            if (total == 0 || listaProductos.isEmpty()) {
                Toast.makeText(this, "Por favor agregue al menos un producto al carrito", Toast.LENGTH_SHORT).show();
                return;
            }

            String titular = etNombreTitular.getText().toString().trim();
            String correo = etCorreoPago.getText().toString().trim();
            String tarjeta = etNumeroTarjeta.getText().toString().trim();

            if (titular.isEmpty() || correo.isEmpty() || tarjeta.isEmpty()) {
                Toast.makeText(this, "Por favor complete todos los campos del formulario de pago", Toast.LENGTH_SHORT).show();
                return;
            }

            Venta nuevaVenta = new Venta(titular, correo, tarjeta, listaProductos, total);
            long idVenta = dbHelper.insertarVenta(nuevaVenta);

            if (idVenta != -1) {
                Toast.makeText(this, "¡Venta registrada con éxito en BD (ID: " + idVenta + ")!", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(Ventas.this, Pago.class);
                startActivity(intent);
            } else {
                Toast.makeText(this, "Error al registrar la venta en la base de datos", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void actualizarCarrito() {
        tvCarritoContenido.setText(listaProductos);
        tvTotal.setText("Total a Pagar: $" + total);
    }
}