package com.rodrigo.hiloyestiloapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Anadir_Producto extends Barra {

    private EditText etEmpresa, etProducto, etDescripcion, etDetalles, etPrecio;
    private TextView tvCardEmpresa, tvCardDetalles;
    private Manager manager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_anadir_producto);

        setupNavSpinner();

        manager = new Manager(this);

        etEmpresa = findViewById(R.id.etEmpresa);
        etProducto = findViewById(R.id.etProducto);
        etDescripcion = findViewById(R.id.etDescripcion);
        etDetalles = findViewById(R.id.etDetalles);
        etPrecio = findViewById(R.id.etPrecio);
        Button btnGenerar = findViewById(R.id.btnGenerar);
        tvCardEmpresa = findViewById(R.id.tvCardEmpresa);
        tvCardDetalles = findViewById(R.id.tvCardDetalles);

        btnGenerar.setOnClickListener(v -> generarProducto());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void generarProducto() {
        String empresa = etEmpresa.getText().toString().trim();
        String producto = etProducto.getText().toString().trim();
        String desc = etDescripcion.getText().toString().trim();
        String detalles = etDetalles.getText().toString().trim();
        String precioStr = etPrecio.getText().toString().trim();

        if (empresa.isEmpty() || producto.isEmpty()) {
            Toast.makeText(this, "Ingresa el nombre de empresa y producto", Toast.LENGTH_SHORT).show();
            return;
        }

        double precio = 0;
        try {
            precio = Double.parseDouble(precioStr);
        } catch (NumberFormatException e) {
            precio = 0;
        }

        long resultado = manager.insertInsumo(1, producto, "General", desc, detalles, precio);
        if (resultado != -1) {
            Toast.makeText(this, "¡Insumo guardado en base de datos! ID: " + resultado, Toast.LENGTH_LONG).show();
            tvCardEmpresa.setText(empresa + " - " + producto);
            tvCardDetalles.setText(desc + "\n" + detalles + "\nPrecio: $" + precioStr);
        } else {
            Toast.makeText(this, "Error al guardar el insumo en la BD", Toast.LENGTH_SHORT).show();
        }
    }
}