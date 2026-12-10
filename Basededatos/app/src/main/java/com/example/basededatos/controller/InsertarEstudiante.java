package com.example.basededatos.controller;

import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.basededatos.databinding.ActivityInsertarEstudianteBinding;
import com.example.basededatos.model.Estudiante;
import com.example.basededatos.model.Manager;

public class InsertarEstudiante extends AppCompatActivity {
    ActivityInsertarEstudianteBinding binding;
    Manager manager;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityInsertarEstudianteBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnInsertar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                int cod = Integer.parseInt(binding.etCodigo.getText().toString());
                String nombre = binding.etNombreEstudiante.getText().toString();
                String apellido = binding.etApellido.getText().toString();
                double nota = Double.parseDouble(binding.etNota.getText().toString());
                String materia = binding.etMateria.getText().toString();

                Estudiante estudiante = new Estudiante(cod, nombre, apellido, nota, materia);

                manager = new Manager(InsertarEstudiante.this);
                long resul = manager.insertEstudiante(estudiante);

                Toast.makeText(InsertarEstudiante.this, "Inserto?" + resul, Toast.LENGTH_SHORT).show();
            }
        });
    }
}