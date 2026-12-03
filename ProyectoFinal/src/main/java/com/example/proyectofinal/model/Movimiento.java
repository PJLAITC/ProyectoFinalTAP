package com.example.proyectofinal.model;

import java.time.LocalDateTime;

/**
 * Representa una operacion bancaria para ver el historial
 *
 * <p>Un movimiento puede corresponder a operaciones como depositos,
 * retiros o transferencias y almacena informacion como el tipo de
 * movimiento, monto, fecha y descripcion</p>
 */

public class Movimiento {

    private int id;
    private String numeroCuenta;
    private TipoMovimiento tipo;
    private double monto;
    private LocalDateTime fecha;
    private String descripcion;

    public Movimiento(int id, String numeroCuenta, TipoMovimiento tipo, double monto, LocalDateTime fecha, String descripcion) {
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

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public TipoMovimiento getTipo() {
        return tipo;
    }

    public void setTipo(TipoMovimiento tipo) {
        this.tipo = tipo;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}