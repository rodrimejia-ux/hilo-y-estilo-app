package com.rodrigo.hiloyestiloapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.rodrigo.hiloyestiloapp.controller.BaseDatosHelper;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Inicializar la base de datos inmediatamente al iniciar la app para mantener la conexión activa
        BaseDatosHelper dbHelper = new BaseDatosHelper(this);
        dbHelper.getWritableDatabase();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnNextCarrito = findViewById(R.id.btnNextCarrito);
        Button btnNextVentas = findViewById(R.id.btnNextVentas);

        btnNextCarrito.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Anadir_Producto.class);
            startActivity(intent);
        });

        btnNextVentas.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Ventas.class);
            startActivity(intent);
        });
    }
}