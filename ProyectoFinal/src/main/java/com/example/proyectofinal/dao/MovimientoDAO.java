package com.example.proyectofinal.dao;

import com.example.proyectofinal.model.Movimiento;
import java.util.List;

/**
 * Define las operaciones de acceso a datos relacionadas con los movimientos bancarios
 *
 * <p>Permite establecer las operaciones necesarias para registrar
 * y consultar los movimientos realizados por las cuentas</p>
 */

public interface MovimientoDAO {

    boolean registrar(Movimiento movimiento);

    List<Movimiento> listarPorCuenta(String numeroCuenta);

}