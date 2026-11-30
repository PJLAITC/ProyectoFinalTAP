package com.example.proyectofinal.controller;

import com.example.proyectofinal.dao.CuentaDAO;
import com.example.proyectofinal.dao.CuentaDAOImpl;
import com.example.proyectofinal.dao.MovimientoDAO;
import com.example.proyectofinal.dao.MovimientoDAOImpl;
import com.example.proyectofinal.model.Cuenta;
import com.example.proyectofinal.model.Movimiento;
import com.example.proyectofinal.model.TipoMovimiento;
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

public class DepositoController {

    @FXML
    private TextField txtMonto;

    @FXML
    private Label lblMensaje;

    private String numeroCuenta;

    private final CuentaDAO cuentaDAO = new CuentaDAOImpl();
    private final MovimientoDAO movimientoDAO = new MovimientoDAOImpl();

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    @FXML
    private void realizarDeposito(ActionEvent event) {

        try {

            double monto = Double.parseDouble(
                    txtMonto.getText().trim()
            );

            if (monto <= 0) {
                lblMensaje.setText("Ingrese un monto valido");
                return;
            }

            Optional<Cuenta> cuenta =
                    cuentaDAO.buscarPorNumero(numeroCuenta);

            if (cuenta.isEmpty()) {
                lblMensaje.setText("La cuenta no existe");
                return;
            }

            double nuevoSaldo =
                    cuenta.get().getSaldo() + monto;

            boolean actualizado =
                    cuentaDAO.actualizarSaldo(
                            numeroCuenta,
                            nuevoSaldo
                    );

            if (actualizado) {

                Movimiento movimiento = new Movimiento(
                        0,
                        numeroCuenta,
                        TipoMovimiento.DEPOSITO,
                        monto,
                        null,
                        "Depósito en cajero"
                );

                movimientoDAO.registrar(movimiento);

                lblMensaje.setText(
                        String.format(
                                "Deposito realizado. Nuevo saldo: $%.2f",
                                nuevoSaldo
                        )
                );

                txtMonto.clear();

            } else {
                lblMensaje.setText("No se pudo realizar el deposito");
            }

        } catch (NumberFormatException e) {

            lblMensaje.setText("Ingrese un numero valido");

        } catch (Exception e) {

            e.printStackTrace();
            lblMensaje.setText("Error al realizar el deposito");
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