package com.example.proyectofinal.controller;

import com.example.proyectofinal.model.Usuario;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class MenuController {

    @FXML
    private Label lblBienvenida;

    @FXML
    private Label lblCuenta;

    private Usuario usuario;
    private String numeroCuenta;

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;

        if (lblBienvenida != null) {
            lblBienvenida.setText("Bienvenido, " + usuario.getNombre());
        }
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;

        if (lblCuenta != null) {
            lblCuenta.setText("Cuenta: " + numeroCuenta);
        }
    }

    @FXML
    private void consultarSaldo(ActionEvent event) {
        abrirVentana(
                "/com/example/proyectofinal/view/saldo.fxml",
                "Consulta de saldo",
                SaldoController.class
        );
    }

    @FXML
    private void abrirDeposito(ActionEvent event) {
        abrirVentana(
                "/com/example/proyectofinal/view/deposito.fxml",
                "Depósito",
                DepositoController.class
        );
    }

    @FXML
    private void abrirRetiro(ActionEvent event) {
        abrirVentana(
                "/com/example/proyectofinal/view/retiro.fxml",
                "Retiro",
                RetiroController.class
        );
    }

    @FXML
    private void abrirTransferencia(ActionEvent event) {
        abrirVentana(
                "/com/example/proyectofinal/view/transferencia.fxml",
                "Transferencia",
                TransferenciaController.class
        );
    }

    @FXML
    private void verMovimientos(ActionEvent event) {
        abrirVentana(
                "/com/example/proyectofinal/view/movimientos.fxml",
                "Movimientos",
                MovimientosController.class
        );
    }

    @FXML
    private void cerrarSesion(ActionEvent event) {

        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/example/proyectofinal/view/login.fxml")
            );

            Parent root = loader.load();

            Stage stage = (Stage) lblCuenta.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("Inicio de Sesión");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void abrirVentana(
            String ruta,
            String titulo,
            Class<?> controlador) {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(ruta)
            );

            Parent root = loader.load();

            Object controller = loader.getController();

            if (controller instanceof SaldoController c) {
                c.setNumeroCuenta(numeroCuenta);
            }

            if (controller instanceof DepositoController c) {
                c.setNumeroCuenta(numeroCuenta);
            }

            if (controller instanceof RetiroController c) {
                c.setNumeroCuenta(numeroCuenta);
            }

            if (controller instanceof TransferenciaController c) {
                c.setNumeroCuenta(numeroCuenta);
            }

            if (controller instanceof MovimientosController c) {
                c.setNumeroCuenta(numeroCuenta);
            }

            Stage stage = (Stage) lblCuenta.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle(titulo);
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}