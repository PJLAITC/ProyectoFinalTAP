package com.example.proyectofinal.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Se genera la conexion de la base de datos con MySQL
 *
 * <p>Proporciona un metodo static para la conexion
 * utilizando los datos de acceso configurados</p>
 */

public class Conexion {

    public interface StrategyConexion {
        Connection conectar() throws SQLException;
    }

    public static class ConexionMySQL implements StrategyConexion {
        private static final String URL = "jdbc:mysql://localhost:3306/CajeroSimulacion";
        private static final String USER = "root";
        private static final String PASSWORD = "0101";

        @Override
        public Connection conectar() throws SQLException {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        }
    }

    public static class ConexionManager {
        private StrategyConexion estrategia;
        public ConexionManager(StrategyConexion estrategia) {
            this.estrategia = estrategia;
        }
        public Connection conectar() throws SQLException {
            return estrategia.conectar();
        }
        public void setEstrategia(StrategyConexion estrategia) {
            this.estrategia = estrategia;
        }
    }

    private static final ConexionManager manager = new ConexionManager(new ConexionMySQL());
    public static Connection getConnection() throws SQLException {
        return manager.conectar();
    }
    public static void setEstrategia(StrategyConexion estrategia) {
        manager.setEstrategia(estrategia);
    }
}

