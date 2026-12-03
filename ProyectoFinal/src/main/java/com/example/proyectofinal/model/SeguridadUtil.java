package com.example.proyectofinal.model;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Se encarga de la seguridad de las contraseñas a travez de la encriptacion
 *
 * <p>Proporciona un metodo para generar hashes SHA-1 utilizados
 * durante el proceso de autenticación de los usuarios</p>
 */

public class SeguridadUtil {
    public static String sha1(String texto) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            byte[] hash = md.digest(texto.getBytes(StandardCharsets.UTF_8));
            StringBuilder resultado = new StringBuilder();
            for (byte b : hash) {
                resultado.append(String.format("%02x", b));
            }
            return resultado.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(
                    "No se pudo generar el hash SHA-1", e
            );
        }
    }
}