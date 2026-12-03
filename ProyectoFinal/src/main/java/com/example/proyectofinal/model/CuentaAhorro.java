package com.example.proyectofinal.model;

/**
 * Representa una cuenta de ahorro dentro del sistema
 *
 * <p>Hereda las caracteristicas generales de {@link Cuenta} y permite
 * representar una cuenta destinada al ahorro</p>
 */

public class CuentaAhorro extends Cuenta {

    public CuentaAhorro(String numeroCuenta, double saldo, Usuario usuario) {
        super(numeroCuenta, saldo, usuario);
    }
}
