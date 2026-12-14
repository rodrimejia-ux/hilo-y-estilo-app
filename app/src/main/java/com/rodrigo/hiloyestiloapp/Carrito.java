package com.rodrigo.hiloyestiloapp;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.rodrigo.hiloyestiloapp.model.CarritoItem;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class Carrito extends Barra {

    private static final long USUARIO_DEMO = 1L;
    private static final double COSTO_ENVIO = 12000.0;

    private Manager manager;
    private LinearLayout llCarritoItems;
    private TextView tvCarritoVacio;
    private TextView tvSubtotalCarrito;
    private TextView tvEnvioCarrito;
    private TextView tvTotalCarrito;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_carrito);

        setupNavSpinner();

        manager = new Manager(this);
        llCarritoItems = findViewById(R.id.llCarritoItems);
        tvCarritoVacio = findViewById(R.id.tvCarritoVacio);
        tvSubtotalCarrito = findViewById(R.id.tvSubtotalCarrito);
        tvEnvioCarrito = findViewById(R.id.tvEnvioCarrito);
        tvTotalCarrito = findViewById(R.id.tvTotalCarrito);

        Button btnProcederPago = findViewById(R.id.btnProcederPago);
        Button btnVaciarCarrito = findViewById(R.id.btnVaciarCarrito);

        btnProcederPago.setOnClickListener(v -> {
            if (manager.calcularTotalCarrito(USUARIO_DEMO) <= 0) {
                Toast.makeText(this, "Tu carrito está vacío", Toast.LENGTH_SHORT).show();
                return;
            }
            startActivity(new Intent(Carrito.this, Ventas.class));
        });

        btnVaciarCarrito.setOnClickListener(v -> {
            manager.vaciarCarrito(USUARIO_DEMO);
            cargarCarrito();
            Toast.makeText(this, "Carrito vaciado", Toast.LENGTH_SHORT).show();
        });

        cargarCarrito();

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
            cargarCarrito();
        }
    }

    private void cargarCarrito() {
        List<CarritoItem> items = manager.listarCarrito(USUARIO_DEMO);

        llCarritoItems.removeAllViews();
        double subtotal = 0;

        for (CarritoItem item : items) {
            subtotal += item.getSubtotal();
            llCarritoItems.addView(crearFila(item));
        }

        tvCarritoVacio.setVisibility(items.isEmpty() ? View.VISIBLE : View.GONE);

        double envio = items.isEmpty() ? 0 : COSTO_ENVIO;
        tvSubtotalCarrito.setText(formatear(subtotal));
        tvEnvioCarrito.setText(formatear(envio));
        tvTotalCarrito.setText(formatear(subtotal + envio));
    }

    private View crearFila(final CarritoItem item) {
        LinearLayout fila = new LinearLayout(this);
        fila.setOrientation(LinearLayout.HORIZONTAL);
        fila.setGravity(Gravity.CENTER_VERTICAL);
        fila.setPadding(dp(12), dp(10), dp(12), dp(10));
        fila.setBackgroundResource(R.drawable.bg_card_item);

        LinearLayout.LayoutParams paramsFila = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        paramsFila.setMargins(0, 0, 0, dp(8));
        fila.setLayoutParams(paramsFila);

        LinearLayout info = new LinearLayout(this);
        info.setOrientation(LinearLayout.VERTICAL);
        info.setLayoutParams(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

        TextView nombre = new TextView(this);
        nombre.setText(item.getNombreInsumo());
        nombre.setTextColor(0xFFFFFFFF);
        nombre.setTextSize(15);
        nombre.setTypeface(null, Typeface.BOLD);

        TextView detalle = new TextView(this);
        detalle.setText(formatear(item.getPrecioUnitario()) + " c/u  ·  Subtotal: " + formatear(item.getSubtotal()));
        detalle.setTextColor(0xFFA0AEC0);
        detalle.setTextSize(12);

        info.addView(nombre);
        info.addView(detalle);

        Button menos = crearBoton("−");
        menos.setOnClickListener(v -> {
            if (item.getCantidad() > 1) {
                manager.actualizarCantidadCarrito(
                        item.getId(),
                        item.getCantidad() - 1,
                        item.getPrecioUnitario());
            } else {
                manager.eliminarCarritoItem(item.getId());
            }
            cargarCarrito();
        });

        TextView cantidad = new TextView(this);
        cantidad.setText(String.valueOf(item.getCantidad()));
        cantidad.setTextColor(0xFFFFFFFF);
        cantidad.setTextSize(14);
        cantidad.setTypeface(null, Typeface.BOLD);
        cantidad.setGravity(Gravity.CENTER);
        cantidad.setLayoutParams(new LinearLayout.LayoutParams(dp(32), LinearLayout.LayoutParams.WRAP_CONTENT));

        Button mas = crearBoton("+");
        mas.setOnClickListener(v -> {
            manager.actualizarCantidadCarrito(
                    item.getId(),
                    item.getCantidad() + 1,
                    item.getPrecioUnitario());
            cargarCarrito();
        });

        Button quitar = new Button(this);
        quitar.setText("×");
        quitar.setTextColor(0xFFFFFFFF);
        quitar.setTextSize(14);
        quitar.setBackgroundResource(R.drawable.bg_counter);
        quitar.setPadding(0, 0, 0, 0);
        quitar.setLayoutParams(new LinearLayout.LayoutParams(dp(32), dp(32)));
        quitar.setOnClickListener(v -> {
            manager.eliminarCarritoItem(item.getId());
            cargarCarrito();
        });

        fila.addView(info);
        fila.addView(menos);
        fila.addView(cantidad);
        fila.addView(mas);
        fila.addView(quitar);

        return fila;
    }

    private Button crearBoton(String texto) {
        Button boton = new Button(this);
        boton.setText(texto);
        boton.setTextColor(0xFFFFFFFF);
        boton.setTextSize(14);
        boton.setBackgroundResource(R.drawable.bg_counter);
        boton.setPadding(0, 0, 0, 0);
        boton.setLayoutParams(new LinearLayout.LayoutParams(dp(32), dp(32)));
        return boton;
    }

    private String formatear(double valor) {
        NumberFormat formato = NumberFormat.getNumberInstance(new Locale("es", "CO"));
        formato.setMaximumFractionDigits(0);
        return "$" + formato.format(valor);
    }

    private int dp(int valor) {
        return (int) (getResources().getDisplayMetrics().density * valor);
    }
}
