package com.example.demo.models;

import java.util.ArrayList;
import java.util.List;

public class Contacto {
    private String nombre;
    private String telefono;

    private static List<Contacto> listaContactos = new ArrayList<>();

    static {
        listaContactos.add(new Contacto("Eder Salazar", "3001234567"));
    }

    public Contacto() {}
    public Contacto(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public static void agregarAInternalList(Contacto c) { listaContactos.add(c); }
    public static List<Contacto> obtenerTodos() { return listaContactos; }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
}