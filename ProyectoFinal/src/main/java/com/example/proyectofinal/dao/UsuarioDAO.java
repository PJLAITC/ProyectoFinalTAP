package com.example.proyectofinal.dao;

import com.example.proyectofinal.model.Usuario;

import java.util.Optional;

public interface UsuarioDAO {

    Optional<Usuario> buscarPorCuentaYPin(
            String numeroCuenta, String pin);

    Optional<Usuario> buscarPorId(int id);

}