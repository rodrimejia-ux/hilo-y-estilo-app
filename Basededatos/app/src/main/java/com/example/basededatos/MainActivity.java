package com.example.basededatos;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.basededatos.databinding.ActivityMainBinding;
import com.example.basededatos.model.Ciudad;
import com.example.basededatos.model.Manager;

public class MainActivity extends AppCompatActivity {

    Manager manager;
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnInsertar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // capturar lo que ingresen en la cajas de texto
                int cod = Integer.parseInt(binding.edtCodiCiudad.getText().toString());
                String nombre = binding.edtNombreCiudad.getText().toString();
                String departamento = binding.edtDepartamento.getText().toString();
                // PASO ESTOS DATOS AL OBJETO CIUDAD ES LO MAS IMPORANTE OJO
                Ciudad ciudad = new Ciudad(cod,nombre,departamento);

                manager = new Manager(MainActivity.this);
                long resul= manager.insertCiudad(ciudad);

                Toast.makeText(MainActivity.this, "Insertó?"+resul, Toast.LENGTH_SHORT).show();

            }
        });
    }
}