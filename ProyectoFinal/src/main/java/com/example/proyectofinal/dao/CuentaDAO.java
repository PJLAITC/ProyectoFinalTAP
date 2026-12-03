package com.example.proyectofinal.dao;

import com.example.proyectofinal.model.Cuenta;
import java.util.List;
import java.util.Optional;

/**
 * Define las operaciones de acceso a datos relacionadas con las cuentas bancarias
 *
 * <p>Establece los metodos necesarios para consultar y modificar
 * la información de las cuentas utilizadas por la aplicacion</p>
 */

public interface CuentaDAO {

    Optional<Cuenta> buscarPorNumero(String numeroCuenta);

    List<Cuenta> listarPorUsuario(int usuarioId);

    boolean actualizarSaldo(String numeroCuenta, double nuevoSaldo);

    boolean existeCuenta(String numeroCuenta);
}
