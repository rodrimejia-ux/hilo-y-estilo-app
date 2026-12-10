package com.example.basededatos.model;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

import androidx.appcompat.app.AppCompatActivity;




    public class Manager {
        ConexionDB ConexionDB;

        SQLiteDatabase db;

        public Manager(Context Context) {
            ConexionDB = new ConexionDB(Context);//Llamamos la conexion

        }

        // Creamos un metodo para abrir la base de datos en modo escritura

        public void openBdWrite() {
            db = ConexionDB.getWritableDatabase();

        }

        public void openBdRead() {
            db = ConexionDB.getReadableDatabase();
        }


        public long insertNOMBRE() {
            openBdWrite();// paso 1 abrir db modo modo escritura
            ContentValues values = new ContentValues();//paso 2 crear un objeto ContentValues
            values.put("CODIGO", 1);
            values.put("NOMBRE", "Popayan");
            values.put("DEPARTAMENTO", "Cauca");

            long resul = db.insert("CIUDAD", null, values);// Es importante ppor que inserta los datos
            return resul;// Me retorna -1 si no inserta y un valor mayor a 0 si  inserta
        }

        // Método para insertar una ciudad recibiendo el objeto Ciudad
        public long insertCiudad(Ciudad ciudad) {
            openBdWrite();
            ContentValues values = new ContentValues();
            values.put("CODIGO", ciudad.getCodigo());
            values.put("NOMBRE", ciudad.getNombre());
            values.put("DEPARTAMENTO", ciudad.getDepartamento());

            return db.insert("CIUDAD", null, values);
        }

        public long insertCiudad(Ciudades ciudad) {
            openBdWrite();
            ContentValues values = new ContentValues();
            values.put("CODIGO", ciudad.getCodigo());
            values.put("NOMBRE", ciudad.getNombre());
            values.put("DEPARTAMENTO", ciudad.getDepartamento());

            return db.insert("CIUDAD", null, values);
        }

        public long insertCiudades(Ciudades ciudad) {
            return insertCiudad(ciudad);
        }

        public long insertEstudiante(Estudiante estudiante) {
            openBdWrite();
            ContentValues values = new ContentValues();
            values.put("CODIGO", estudiante.getCodigo());
            values.put("NOMBRE", estudiante.getNombre());
            values.put("APELLIDO", estudiante.getApellido());
            values.put("NOTA", estudiante.getNota());
            values.put("MATERIA", estudiante.getMateria());

            long resul = db.insert("ESTUDIANTE", null, values);
            return resul;
        }

        public long insertEstudiantes(Estudiante estudiante) {
            return insertEstudiante(estudiante);
        }
    }

