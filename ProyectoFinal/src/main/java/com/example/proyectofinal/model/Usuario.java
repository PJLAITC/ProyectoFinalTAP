package com.example.proyectofinal.model;

public class Usuario {

    private int id;
    private String nombre;
    private String pin;

    public Usuario(int id, String nombre, String pin) {
        this.id = id;
        this.nombre = nombre;
        this.pin = pin;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }
}