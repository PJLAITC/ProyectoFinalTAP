package com.example.proyectofinal.controller;

import com.example.proyectofinal.dao.CuentaDAO;
import com.example.proyectofinal.dao.CuentaDAOImpl;
import com.example.proyectofinal.model.Cuenta;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import com.example.proyectofinal.view.MainApp;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import java.io.IOException;
import java.util.Optional;

/**
 * Controlador de la ventana de consulta de saldo
 *
 * <p>Obtiene la información de la cuenta seleccionada y muestra
 * al usuario su numero de cuenta y saldo disponible</p>
 */

public class SaldoController {

    @FXML
    private Label lblCuenta;

    @FXML
    private Label lblSaldo;

    private String numeroCuenta;
    private final CuentaDAO cuentaDAO = new CuentaDAOImpl();

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
        lblCuenta.setText("Cuenta: " + numeroCuenta);
        cargarSaldo();
    }

    private void cargarSaldo() {
        Optional<Cuenta> cuenta = cuentaDAO.buscarPorNumero(numeroCuenta);
        if (cuenta.isPresent()) {
            double saldo = cuenta.get().getSaldo();
            lblSaldo.setText(String.format("$%.2f", saldo));
        } else {
            lblSaldo.setText("No disponible");
        }
    }

    @FXML
    private void regresarMenu(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(MainApp.class.getResource("menu.fxml"));
            Parent root = loader.load();
            MenuController controller = loader.getController();
            controller.setNumeroCuenta(numeroCuenta);
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Cajero Automatico");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}