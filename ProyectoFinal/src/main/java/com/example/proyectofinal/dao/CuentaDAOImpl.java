package com.example.proyectofinal.dao;

import com.example.proyectofinal.conexion.Conexion;
import com.example.proyectofinal.model.Cuenta;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CuentaDAOImpl implements CuentaDAO {

    @Override
    public Optional<Cuenta> buscarPorNumero(String numeroCuenta) {

        String sql = """
                SELECT numero_cuenta, saldo, tipo, usuario_id
                FROM cuentas
                WHERE numero_cuenta = ?
                """;

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, numeroCuenta);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Cuenta cuenta = new Cuenta(
                        rs.getString("numero_cuenta"),
                        rs.getDouble("saldo"),
                        rs.getInt("usuario_id"),
                        rs.getString("tipo")
                );

                return Optional.of(cuenta);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return Optional.empty();
    }

    @Override
    public List<Cuenta> listarPorUsuario(int usuarioId) {
        return new ArrayList<>();
    }

    @Override
    public boolean actualizarSaldo(
            String numeroCuenta, double nuevoSaldo) {

        String sql = """
                UPDATE cuentas
                SET saldo = ?
                WHERE numero_cuenta = ?
                """;

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, nuevoSaldo);
            ps.setString(2, numeroCuenta);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean existeCuenta(String numeroCuenta) {
        return buscarPorNumero(numeroCuenta).isPresent();
    }
}