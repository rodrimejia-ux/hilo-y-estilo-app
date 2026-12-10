package com.example.basededatos.model;

public class Estudiante {
    private int codigo;
    private String nombre;
    private String apellido;
    private double nota;
    private String materia;

    public Estudiante(int codigo, String nombre, String apellido, double nota, String materia) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.apellido = apellido;
        this.nota = nota;
        this.materia = materia;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }

    public int getCodigo() {
        return this.codigo;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getApellido() {
        return this.apellido;
    }

    public double getNota() {
        return this.nota;
    }

    public String getMateria() {
        return this.materia;
    }
}
