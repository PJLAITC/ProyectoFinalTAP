package com.example.proyectofinal.dao;

import com.example.proyectofinal.model.Cuenta;

import java.util.List;
import java.util.Optional;

public interface CuentaDAO {

    Optional<Cuenta> buscarPorNumero(String numeroCuenta);

    List<Cuenta> listarPorUsuario(int usuarioId);

    boolean actualizarSaldo(String numeroCuenta, double nuevoSaldo);

    boolean existeCuenta(String numeroCuenta);
}
