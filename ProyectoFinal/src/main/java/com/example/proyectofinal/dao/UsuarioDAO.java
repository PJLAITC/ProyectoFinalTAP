package com.example.proyectofinal.dao;

import com.example.proyectofinal.model.Usuario;
import java.util.Optional;

/**
 * Define las operaciones de acceso a datos relacionadas con los usuarios de la bd
 *
 * <p>Esta interfaz establece las operaciones que deben implementar
 * las clases encargadas de consultar la informacion de los usuarios
 * en la base de datos</p>
 */

public interface UsuarioDAO {

    Optional<Usuario> buscarPorNombreYPassword(String nombre, String password);

    Optional<Usuario> buscarPorId(int id);
}