package com.example.proyectofinal.dao;

import com.example.proyectofinal.conexion.Conexion;
import com.example.proyectofinal.model.Movimiento;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MovimientoDAOImpl implements MovimientoDAO {

    @Override
    public boolean registrar(Movimiento movimiento) {

        String sql = """
                INSERT INTO movimientos
                (numero_cuenta, tipo, monto, fecha, descripcion)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, movimiento.getNumeroCuenta());
            ps.setString(2, movimiento.getTipo().name());
            ps.setDouble(3, movimiento.getMonto());
            ps.setObject(4, movimiento.getFecha());
            ps.setString(5, movimiento.getDescripcion());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Movimiento> listarPorCuenta(
            String numeroCuenta) {

        List<Movimiento> movimientos = new ArrayList<>();

        // SELECT de movimientos aquí

        return movimientos;
    }
}