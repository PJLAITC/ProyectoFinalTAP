package com.example.proyectofinal.controller;

import com.example.proyectofinal.dao.CuentaDAO;
import com.example.proyectofinal.dao.CuentaDAOImpl;
import com.example.proyectofinal.model.Cuenta;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.util.Optional;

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

        Optional<Cuenta> cuenta =
                cuentaDAO.buscarPorNumero(numeroCuenta);

        if (cuenta.isPresent()) {

            double saldo = cuenta.get().getSaldo();

            lblSaldo.setText(String.format("$%.2f", saldo));

        } else {

            lblSaldo.setText("No disponible");
        }
    }

    @FXML
    private void regresarMenu(ActionEvent event) {

        Stage stage = (Stage) lblSaldo.getScene().getWindow();

        stage.close();
    }
}