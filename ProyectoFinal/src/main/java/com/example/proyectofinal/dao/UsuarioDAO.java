package com.example.proyectofinal.dao;

import com.example.proyectofinal.model.Usuario;
import java.util.Optional;

public interface UsuarioDAO {

    Optional<Usuario> buscarPorNombreYPassword(
            String nombre, String password
    );

    Optional<Usuario> buscarPorId(int id);
}