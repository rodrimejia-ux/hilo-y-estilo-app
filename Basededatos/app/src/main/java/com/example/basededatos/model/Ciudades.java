package com.example.basededatos.model;

public class Ciudades {

    private int codigo;
    private String nombre;
    private String departamento;

    // CONSTRUCTOR PARAMETRO RESIVE EL MISMO NOMBRE DE LA CLASE

    public Ciudades(int codigo, String nombre, String departamento){//resibir los datos de un lado a otro
        this.codigo = codigo;
        this.nombre = nombre;
        this.departamento= departamento;
    }

    public void setNombre(String nombre ){
        this.nombre = nombre;
    }

    public  void setDeportamento(String departamento){
        this.departamento = departamento;
    }

    public void setCodigo(int codigo){
        this.codigo = codigo;
    }

    public int getCodigo(){
        return this.codigo;
    }

    public String getNombre(){
        return this.nombre;
    }
    public String getDepartamento(){
        return this.departamento;
    }


}