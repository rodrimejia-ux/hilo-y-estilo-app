package com.rodrigo.hiloyestiloapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.rodrigo.hiloyestiloapp.controller.BaseDatosHelper;
import com.rodrigo.hiloyestiloapp.model.Producto;

import java.util.List;

public class Anadir_Producto extends AppCompatActivity {

    EditText etEmpresa, etProducto, etDescripcion, etDetalles, etPrecio;
    Button btnGenerar;
    TextView tvCardEmpresa, tvCardDetalles;
    BaseDatosHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_anadir_producto);

        dbHelper = new BaseDatosHelper(this);

        etEmpresa = findViewById(R.id.etEmpresa);
        etProducto = findViewById(R.id.etProducto);
        etDescripcion = findViewById(R.id.etDescripcion);
        etDetalles = findViewById(R.id.etDetalles);
        etPrecio = findViewById(R.id.etPrecio);
        btnGenerar = findViewById(R.id.btnGenerar);
        tvCardEmpresa = findViewById(R.id.tvCardEmpresa);
        tvCardDetalles = findViewById(R.id.tvCardDetalles);

        cargarProductosDesdeBD();

        btnGenerar.setOnClickListener(v -> {
            String empresa = etEmpresa.getText().toString().trim();
            String producto = etProducto.getText().toString().trim();
            String descripcion = etDescripcion.getText().toString().trim();
            String detalles = etDetalles.getText().toString().trim();
            String precio = etPrecio.getText().toString().trim();

            if (empresa.isEmpty() && producto.isEmpty()) {
                Toast.makeText(this, "Por favor ingrese al menos la empresa o el producto", Toast.LENGTH_SHORT).show();
                return;
            }

            Producto nuevoProducto = new Producto(empresa, producto, descripcion, detalles, precio);
            long idGuardado = dbHelper.insertarProducto(nuevoProducto);

            if (idGuardado != -1) {
                Toast.makeText(this, "¡Guardado exitosamente en BD (ID: " + idGuardado + ")!", Toast.LENGTH_SHORT).show();
                limpiarFormulario();
                cargarProductosDesdeBD();
            } else {
                Toast.makeText(this, "Error al guardar en la base de datos", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void limpiarFormulario() {
        etEmpresa.setText("");
        etProducto.setText("");
        etDescripcion.setText("");
        etDetalles.setText("");
        etPrecio.setText("");
    }

    private void cargarProductosDesdeBD() {
        List<Producto> productos = dbHelper.obtenerTodosLosProductos();

        if (productos.isEmpty()) {
            tvCardEmpresa.setText("Catálogo Registrado en BD (0)");
            tvCardDetalles.setText("No hay productos registrados en la base de datos todavía.");
            return;
        }

        tvCardEmpresa.setText("Catálogo Registrado en BD (" + productos.size() + ")");
        StringBuilder sb = new StringBuilder();

        for (Producto p : productos) {
            sb.append("📌 ID: ").append(p.getId()).append("\n")
              .append("Empresa: ").append(p.getEmpresa()).append("\n")
              .append("Insumo: ").append(p.getNombre()).append("\n")
              .append("Descripción: ").append(p.getDescripcion()).append("\n")
              .append("Detalles: ").append(p.getDetalles()).append("\n")
              .append("Precio: ").append(p.getPrecio()).append("\n")
              .append("─────────────────────────────\n");
        }

        tvCardDetalles.setText(sb.toString().trim());
    }
}