package com.example.proyectofinal.dao;

import com.example.proyectofinal.model.Movimiento;

import java.util.List;

public interface MovimientoDAO {

    boolean registrar(Movimiento movimiento);

    List<Movimiento> listarPorCuenta(String numeroCuenta);

}