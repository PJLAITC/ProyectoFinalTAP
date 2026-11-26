package com.example.proyectofinal.model;

import java.time.LocalDateTime;

public class Movimiento {

    private int id;
    private String numeroCuenta;
    private TipoMovimiento tipo;
    private double monto;
    private LocalDateTime fecha;
    private String descripcion;

    public Movimiento(int id, String numeroCuenta,
                      TipoMovimiento tipo, double monto,
                      LocalDateTime fecha, String descripcion) {

        this.id = id;
        this.numeroCuenta = numeroCuenta;
        this.tipo = tipo;
        this.monto = monto;
        this.fecha = fecha;
        this.descripcion = descripcion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}