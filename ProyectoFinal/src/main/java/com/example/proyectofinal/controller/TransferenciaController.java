package com.example.proyectofinal.controller;

import com.example.proyectofinal.dao.CuentaDAO;
import com.example.proyectofinal.dao.CuentaDAOImpl;
import com.example.proyectofinal.model.Cuenta;
import com.example.proyectofinal.view.MainApp;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Optional;

public class TransferenciaController {

    @FXML
    private Label lblCuentaOrigen;

    @FXML
    private TextField txtCuentaDestino;

    @FXML
    private TextField txtMonto;

    @FXML
    private Label lblMensaje;

    private String numeroCuenta;

    private final CuentaDAO cuentaDAO =
            new CuentaDAOImpl();

    public void setNumeroCuenta(String numeroCuenta) {

        this.numeroCuenta = numeroCuenta;

        lblCuentaOrigen.setText(numeroCuenta);
    }

    @FXML
    private void realizarTransferencia(ActionEvent event) {

        try {

            String cuentaDestino =
                    txtCuentaDestino.getText().trim();

            double monto =
                    Double.parseDouble(
                            txtMonto.getText().trim()
                    );

            if (cuentaDestino.isEmpty()) {
                lblMensaje.setText(
                        "Ingrese la cuenta destino."
                );
                return;
            }

            if (cuentaDestino.equals(numeroCuenta)) {
                lblMensaje.setText(
                        "No puede transferir a la misma cuenta."
                );
                return;
            }

            if (monto <= 0) {
                lblMensaje.setText(
                        "Ingrese un monto válido."
                );
                return;
            }

            Optional<Cuenta> origen =
                    cuentaDAO.buscarPorNumero(numeroCuenta);

            if (origen.isEmpty()) {
                lblMensaje.setText(
                        "La cuenta origen no existe."
                );
                return;
            }

            if (!cuentaDAO.existeCuenta(cuentaDestino)) {
                lblMensaje.setText(
                        "La cuenta destino no existe."
                );
                return;
            }

            double saldoOrigen =
                    origen.get().getSaldo();

            if (monto > saldoOrigen) {
                lblMensaje.setText(
                        "Fondos insuficientes."
                );
                return;
            }

            Optional<Cuenta> destino =
                    cuentaDAO.buscarPorNumero(cuentaDestino);

            if (destino.isEmpty()) {
                lblMensaje.setText(
                        "No se encontró la cuenta destino."
                );
                return;
            }

            double nuevoSaldoOrigen =
                    saldoOrigen - monto;

            double nuevoSaldoDestino =
                    destino.get().getSaldo() + monto;

            boolean retiro =
                    cuentaDAO.actualizarSaldo(
                            numeroCuenta,
                            nuevoSaldoOrigen
                    );

            boolean deposito =
                    cuentaDAO.actualizarSaldo(
                            cuentaDestino,
                            nuevoSaldoDestino
                    );

            if (retiro && deposito) {

                lblMensaje.setText(
                        "Transferencia realizada correctamente."
                );

                txtCuentaDestino.clear();
                txtMonto.clear();

            } else {

                lblMensaje.setText(
                        "No se pudo realizar la transferencia."
                );
            }

        } catch (NumberFormatException e) {

            lblMensaje.setText(
                    "Ingrese un monto válido."
            );

        } catch (Exception e) {

            e.printStackTrace();

            lblMensaje.setText(
                    "Error al realizar la transferencia."
            );
        }
    }

    @FXML
    private void regresarMenu(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    MainApp.class.getResource("menu.fxml")
            );

            Parent root = loader.load();

            MenuController controller = loader.getController();
            controller.setNumeroCuenta(numeroCuenta);

            Stage stage = (Stage) ((javafx.scene.Node) event.getSource())
                    .getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("Cajero Automatico");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}