package org.example.model;

public class Cliente {


    private final String nombre;
    private final String apellido;
    private final String codigoPostal;

    public Cliente(String nombre, String apellido, String codigoPostal) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.codigoPostal = codigoPostal;
    }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getCodigoPostal() { return codigoPostal; }

}
