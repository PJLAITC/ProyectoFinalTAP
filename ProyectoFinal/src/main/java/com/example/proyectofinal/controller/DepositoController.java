package com.example.proyectofinal.controller;

import com.example.proyectofinal.dao.CuentaDAO;
import com.example.proyectofinal.dao.CuentaDAOImpl;
import com.example.proyectofinal.dao.MovimientoDAO;
import com.example.proyectofinal.dao.MovimientoDAOImpl;
import com.example.proyectofinal.model.Cuenta;
import com.example.proyectofinal.model.Movimiento;
import com.example.proyectofinal.model.TipoMovimiento;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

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
                lblMensaje.setText("Ingrese un monto válido.");
                return;
            }

            Optional<Cuenta> cuenta =
                    cuentaDAO.buscarPorNumero(numeroCuenta);

            if (cuenta.isEmpty()) {
                lblMensaje.setText("La cuenta no existe.");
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
                                "Depósito realizado. Nuevo saldo: $%.2f",
                                nuevoSaldo
                        )
                );

                txtMonto.clear();

            } else {
                lblMensaje.setText("No se pudo realizar el depósito.");
            }

        } catch (NumberFormatException e) {

            lblMensaje.setText("Ingrese un monto numérico válido.");

        } catch (Exception e) {

            e.printStackTrace();
            lblMensaje.setText("Error al realizar el depósito.");
        }
    }

    @FXML
    private void regresarMenu(ActionEvent event) {

        Stage stage = (Stage) txtMonto.getScene().getWindow();

        stage.close();
    }
}