package com.example.proyectofinal.dao;

import com.example.proyectofinal.conexion.Conexion;
import com.example.proyectofinal.model.Usuario;

import java.sql.*;
import java.util.Optional;

public class UsuarioDAOImpl implements UsuarioDAO {

    @Override
    public Optional<Usuario> buscarPorId(int id) {

        String sql = """
                SELECT id, nombre, pin
                FROM usuarios
                WHERE id = ?
                """;

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Usuario usuario = new Usuario(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("pin")
                );

                return Optional.of(usuario);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return Optional.empty();
    }

    @Override
    public Optional<Usuario> buscarPorCuentaYPin(
            String numeroCuenta, String pin) {

        String sql = """
                SELECT u.id, u.nombre, u.pin
                FROM usuarios u
                INNER JOIN cuentas c
                    ON u.id = c.usuario_id
                WHERE c.numero_cuenta = ?
                AND u.pin = ?
                """;

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, numeroCuenta);
            ps.setString(2, pin);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Usuario usuario = new Usuario(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("pin")
                );

                return Optional.of(usuario);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return Optional.empty();
    }
}