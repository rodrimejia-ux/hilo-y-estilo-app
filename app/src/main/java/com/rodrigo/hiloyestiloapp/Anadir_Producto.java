package com.rodrigo.hiloyestiloapp;

import android.database.Cursor;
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

        manager = new Manager(this);
        setupNavSpinner();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etEmpresa = findViewById(R.id.etEmpresa);
        etProducto = findViewById(R.id.etProducto);
        etDescripcion = findViewById(R.id.etDescripcion);
        etDetalles = findViewById(R.id.etDetalles);
        etPrecio = findViewById(R.id.etPrecio);
        Button btnGenerar = findViewById(R.id.btnGenerar);
        tvCardEmpresa = findViewById(R.id.tvCardEmpresa);
        tvCardDetalles = findViewById(R.id.tvCardDetalles);

        btnGenerar.setOnClickListener(v -> guardarYGenerarFicha());

        cargarUltimoProducto();
    }

    private void guardarYGenerarFicha() {
        String empresa = etEmpresa.getText().toString().trim();
        String nombreProd = etProducto.getText().toString().trim();
        String descripcion = etDescripcion.getText().toString().trim();
        String detalles = etDetalles.getText().toString().trim();
        String precioStr = etPrecio.getText().toString().trim();

        if (empresa.isEmpty() || nombreProd.isEmpty()) {
            Toast.makeText(this, "Ingresa al menos la empresa y el producto", Toast.LENGTH_SHORT).show();
            return;
        }

        double precio = 0.0;
        if (!precioStr.isEmpty()) {
            try {
                precio = Double.parseDouble(precioStr);
            } catch (NumberFormatException ignored) {
            }
        }

        Producto producto = new Producto(1, nombreProd, "Hilos", descripcion, detalles, precio);
        long result = manager.insertProducto(producto);

        if (result != -1) {
            tvCardEmpresa.setText(empresa + " - " + nombreProd);
            tvCardDetalles.setText("Desc: " + descripcion + "\nDetalles: " + detalles + "\nPrecio: $" + precio);
            Toast.makeText(this, "¡Producto guardado exitosamente en BD!", Toast.LENGTH_SHORT).show();
            limpiarCampos();
        } else {
            Toast.makeText(this, "Error al guardar el producto", Toast.LENGTH_SHORT).show();
        }
    }

    private void cargarUltimoProducto() {
        Cursor cursor = manager.obtenerUltimoProducto();
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                int idxNombre = cursor.getColumnIndex("nombre");
                int idxDesc = cursor.getColumnIndex("descripcion");
                int idxDetalles = cursor.getColumnIndex("detalles");
                int idxPrecio = cursor.getColumnIndex("precio");

                String nombre = idxNombre != -1 ? cursor.getString(idxNombre) : "";
                String desc = idxDesc != -1 ? cursor.getString(idxDesc) : "";
                String detalles = idxDetalles != -1 ? cursor.getString(idxDetalles) : "";
                double precio = idxPrecio != -1 ? cursor.getDouble(idxPrecio) : 0.0;

                tvCardEmpresa.setText("Hilo y Estilo - " + nombre);
                tvCardDetalles.setText("Desc: " + desc + "\nDetalles: " + detalles + "\nPrecio: $" + precio);
            }
            cursor.close();
        }
    }

    private void limpiarCampos() {
        etEmpresa.setText("");
        etProducto.setText("");
        etDescripcion.setText("");
        etDetalles.setText("");
        etPrecio.setText("");
    }
}
