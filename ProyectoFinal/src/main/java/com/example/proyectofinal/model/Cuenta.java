package com.example.proyectofinal.model;

/**
 * Se representa una cuenta bancaria dentro del sistema
 *
 * <p>Contiene la información general de una cuenta, como el numero
 * de cuenta, saldo y tipo de cuenta</p>
 *
 * <p>Esta clase sirve como base para los diferentes tipos de cuentas
 * implementados en el sistema</p>
 */

public class Cuenta {

    private String numeroCuenta;
    private double saldo;
    private Usuario usuario;

    public Cuenta(String numeroCuenta, double saldo, Usuario usuario) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.usuario = usuario;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}