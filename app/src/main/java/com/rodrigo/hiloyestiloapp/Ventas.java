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

import com.rodrigo.hiloyestiloapp.model.CarritoItem;

import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class Ventas extends Barra {

    private static final int USUARIO_DEMO = 1;
    private static final double COSTO_ENVIO = 12000.0;

    private EditText etTitular, etCorreoPago, etTarjeta;
    private TextView tvCarritoContenido, tvTotal;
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
        tvCarritoContenido = findViewById(R.id.tvCarritoContenido);
        tvTotal = findViewById(R.id.tvTotal);

        Button btnConfirmarPago = findViewById(R.id.btnConfirmarPago);
        Button btnAgregar1 = findViewById(R.id.btnAgregar1);
        Button btnAgregar2 = findViewById(R.id.btnAgregar2);

        btnConfirmarPago.setOnClickListener(v -> confirmarPago());
        btnAgregar1.setOnClickListener(v -> agregarProducto("Material de Formación A", 45000.0));
        btnAgregar2.setOnClickListener(v -> agregarProducto("Kit de Herramientas B", 80000.0));

        actualizarCarrito();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (manager != null) {
            actualizarCarrito();
        }
    }

    private void agregarProducto(String nombre, double precio) {
        long insumoId = manager.obtenerOCrearInsumo(nombre, "General", precio);
        if (insumoId == -1) {
            Toast.makeText(this, "No se pudo agregar el producto", Toast.LENGTH_SHORT).show();
            return;
        }

        manager.agregarAlCarrito(USUARIO_DEMO, insumoId, 1, precio);
        actualizarCarrito();
        Toast.makeText(this, nombre + " agregado al carrito", Toast.LENGTH_SHORT).show();
    }

    private void actualizarCarrito() {
        List<CarritoItem> items = manager.listarCarrito(USUARIO_DEMO);

        if (items.isEmpty()) {
            tvCarritoContenido.setText("• No hay productos");
        } else {
            StringBuilder contenido = new StringBuilder();
            for (CarritoItem item : items) {
                contenido.append("• ")
                        .append(item.getNombreInsumo())
                        .append(" x")
                        .append(item.getCantidad())
                        .append(" = ")
                        .append(formatear(item.getSubtotal()))
                        .append("\n");
            }
            tvCarritoContenido.setText(contenido.toString().trim());
        }

        double subtotal = manager.calcularTotalCarrito(USUARIO_DEMO);
        tvTotal.setText("Total productos: " + formatear(subtotal));
    }

    private void confirmarPago() {
        String titular = etTitular.getText().toString().trim();
        String correo = etCorreoPago.getText().toString().trim();
        String tarjeta = etTarjeta.getText().toString().trim();

        if (titular.isEmpty() || correo.isEmpty() || tarjeta.isEmpty()) {
            Toast.makeText(this, "Por favor completa los datos de pago", Toast.LENGTH_SHORT).show();
            return;
        }

        double subtotal = manager.calcularTotalCarrito(USUARIO_DEMO);
        if (subtotal <= 0) {
            Toast.makeText(this, "El carrito está vacío", Toast.LENGTH_SHORT).show();
            return;
        }

        double total = subtotal + COSTO_ENVIO;
        String fecha = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());

        long resultado = manager.insertVenta(USUARIO_DEMO, fecha, subtotal, COSTO_ENVIO, total, "PAGADO");
        if (resultado != -1) {
            manager.vaciarCarrito(USUARIO_DEMO);
            actualizarCarrito();
            etTitular.setText("");
            etCorreoPago.setText("");
            etTarjeta.setText("");
            Toast.makeText(this, "Pago registrado. Total: " + formatear(total), Toast.LENGTH_LONG).show();
        } else {
            Toast.makeText(this, "Error al registrar la venta en la BD", Toast.LENGTH_SHORT).show();
        }
    }

    private String formatear(double valor) {
        NumberFormat formato = NumberFormat.getNumberInstance(new Locale("es", "CO"));
        formato.setMaximumFractionDigits(0);
        return "$" + formato.format(valor);
    }
}
