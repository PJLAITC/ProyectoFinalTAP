package com.example.proyectofinal.dao;

import com.example.proyectofinal.conexion.Conexion;
import com.example.proyectofinal.model.Movimiento;
import com.example.proyectofinal.model.TipoMovimiento;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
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
            ps.setTimestamp(
                    4,
                    Timestamp.valueOf(movimiento.getFecha())
            );
            ps.setString(5, movimiento.getDescripcion());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Movimiento> listarPorCuenta(String numeroCuenta) {

        List<Movimiento> movimientos = new ArrayList<>();

        String sql = """
                SELECT id, numero_cuenta, tipo, monto, fecha, descripcion
                FROM movimientos
                WHERE numero_cuenta = ?
                ORDER BY fecha DESC
                """;

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, numeroCuenta);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Movimiento movimiento = new Movimiento(
                        rs.getInt("id"),
                        rs.getString("numero_cuenta"),
                        TipoMovimiento.valueOf(
                                rs.getString("tipo")
                        ),
                        rs.getDouble("monto"),
                        rs.getTimestamp("fecha")
                                .toLocalDateTime(),
                        rs.getString("descripcion")
                );

                movimientos.add(movimiento);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return movimientos;
    }
}