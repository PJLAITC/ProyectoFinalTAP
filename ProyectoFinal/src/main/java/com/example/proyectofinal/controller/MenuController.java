package com.example.proyectofinal.controller;

import com.example.proyectofinal.model.Usuario;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import java.net.URL;

/**
 * Controlador del menu principal
 *
 * <p>Gestiona las opciones disponibles para el usuario luego
 * de iniciar sesion, como consultar saldo, realizar depositos,
 * retiros, transferencias y consultar movimientos</p>
 */

public class MenuController {

    private Usuario usuario;
    private String numeroCuenta;

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    @FXML
    private void consultarSaldo(ActionEvent event) {
        abrirVentana(
                event,
                "saldo.fxml",
                "Consulta de saldo",
                SaldoController.class
        );
    }

    @FXML
    private void abrirDeposito(ActionEvent event) {
        abrirVentana(
                event,
                "deposito.fxml",
                "Deposito",
                DepositoController.class
        );
    }

    @FXML
    private void abrirRetiro(ActionEvent event) {
        abrirVentana(
                event,
                "retiro.fxml",
                "Retiro",
                RetiroController.class
        );
    }

    @FXML
    private void abrirTransferencia(ActionEvent event) {
        abrirVentana(
                event,
                "transferencia.fxml",
                "Transferencia",
                TransferenciaController.class
        );
    }

    @FXML
    private void verMovimientos(ActionEvent event) {
        abrirVentana(
                event,
                "movimientos.fxml",
                "Movimientos",
                MovimientosController.class
        );
    }

    @FXML
    private void cerrarSesion(ActionEvent event) {
        abrirVentana(event, "login.fxml", "Inicio de Sesión", null);
    }

    private void abrirVentana(ActionEvent event, String archivo, String titulo, Class<?> controlador) {
        try {
            URL ruta = com.example.proyectofinal.view.MainApp.class
                    .getResource(archivo);

            if (ruta == null) {
                System.out.println("No se encontro el archivo: " + archivo);
                return;
            }

            FXMLLoader loader = new FXMLLoader(ruta);
            Parent root = loader.load();

            if (controlador != null) {
                Object nuevoControlador = loader.getController();
                try {
                    controlador.getMethod("setNumeroCuenta", String.class).invoke(nuevoControlador, numeroCuenta);
                } catch (NoSuchMethodException e) {
                    System.out.println("El controlador no tiene setNumeroCuenta(): " + controlador.getSimpleName());
                }
            }

            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle(titulo);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ReflectiveOperationException e) {
            e.printStackTrace();
        }
    }
}
