package com.example.proyectofinal.dao;

import com.example.proyectofinal.conexion.Conexion;
import com.example.proyectofinal.model.Cuenta;
import com.example.proyectofinal.model.Usuario;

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

                // Crear el objeto Usuario usando el ID de la cuenta
                Usuario usuario = new Usuario(
                        rs.getInt("usuario_id"),
                        "",
                        ""
                );
                usuario.setId(rs.getInt("usuario_id"));

                Cuenta cuenta = new Cuenta(
                        rs.getString("numero_cuenta"),
                        rs.getDouble("saldo"),
                        usuario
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

        List<Cuenta> cuentas = new ArrayList<>();

        String sql = """
                SELECT numero_cuenta, saldo, tipo, usuario_id
                FROM cuentas
                WHERE usuario_id = ?
                """;

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, usuarioId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Usuario usuario = new Usuario(
                        rs.getInt("usuario_id"),
                        "",
                        ""
                );
                usuario.setId(rs.getInt("usuario_id"));

                Cuenta cuenta = new Cuenta(
                        rs.getString("numero_cuenta"),
                        rs.getDouble("saldo"),
                        usuario
                );

                cuentas.add(cuenta);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return cuentas;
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