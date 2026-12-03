package com.example.proyectofinal.model;

/**
 * Representa una cuenta corriente dentro del sistema bancario
 *
 * <p>Hereda las caracteristicas generales de {@link Cuenta} y permite
 * representar una cuenta utilizada para operaciones corrientes</p>
 */

public class CuentaCorriente extends Cuenta {

    public CuentaCorriente(String numeroCuenta, double saldo, Usuario usuario) {
        super(numeroCuenta, saldo, usuario);
    }

}