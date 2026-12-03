package com.example.proyectofinal.model;

/**
 * Representa a un usuario registrado en el sistema
 *
 * <p>Contiene la informacion basica del usuario, como su identificador,
 * nombre y contraseña</p>
 */

public class Usuario {

    private int id;
    private String nombre;
    private String password;

    public Usuario(int id, String nombre, String password) {
        this.id = id;
        this.nombre = nombre;
        this.password = password;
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

    public String getpassword() {
        return password;
    }

    public void setPin(String password) {
        this.password = password;
    }
}