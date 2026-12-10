package com.rodrigo.hiloyestiloapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

public class Barra extends AppCompatActivity {

    protected Spinner spinnerMenu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    protected void setupNavSpinner() {
        spinnerMenu = findViewById(R.id.spinnerMenu);
        if (spinnerMenu != null) {
            String[] opciones = {
                    "Navegación general...",
                    "Inicio",
                    "Gestión Textil",
                    "Envíos Nacionales",
                    "Catálogo de Telas",
                    "Añadir Producto",
                    "Carrito",
                    "Ventas",
                    "Contacto",
                    "Tarjetas",
                    "Disponibles",
                    "Registro Empresa",
                    "Registro Usuario"
            };

            ArrayAdapter<String> adapter = new ArrayAdapter<>(
                    this,
                    android.R.layout.simple_spinner_item,
                    opciones
            );
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spinnerMenu.setAdapter(adapter);

            spinnerMenu.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    if (position == 0) return;
                    Class<?> targetClass = null;
                    switch (position) {
                        case 1:
                            targetClass = Inicio.class;
                            break;
                        case 2:
                            targetClass = GestionTextilActivity.class;
                            break;
                        case 3:
                            targetClass = Envios_nacionales.class;
                            break;
                        case 4:
                            targetClass = CatalogoTelas.class;
                            break;
                        case 5:
                            targetClass = Anadir_Producto.class;
                            break;
                        case 6:
                            targetClass = Carrito.class;
                            break;
                        case 7:
                            targetClass = Ventas.class;
                            break;
                        case 8:
                            targetClass = ContactoActivity.class;
                            break;
                        case 9:
                            targetClass = tarjetas.class;
                            break;
                        case 10:
                            targetClass = DisponiblesActivity.class;
                            break;
                        case 11:
                            targetClass = Registro_empresa.class;
                            break;
                        case 12:
                            targetClass = registro_usuario.class;
                            break;
                    }
                    if (targetClass != null && !Barra.this.getClass().equals(targetClass)) {
                        Intent intent = new Intent(Barra.this, targetClass);
                        startActivity(intent);
                    }
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {
                }
            });
        }
    }
}