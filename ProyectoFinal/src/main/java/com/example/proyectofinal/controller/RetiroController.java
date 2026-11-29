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

public class RetiroController {

    @FXML
    private Label lblSaldo;

    @FXML
    private TextField txtMonto;

    @FXML
    private Label lblMensaje;

    private String numeroCuenta;

    private final CuentaDAO cuentaDAO = new CuentaDAOImpl();
    private final MovimientoDAO movimientoDAO = new MovimientoDAOImpl();

    public void setNumeroCuenta(String numeroCuenta) {

        this.numeroCuenta = numeroCuenta;

        cargarSaldo();
    }

    private void cargarSaldo() {

        Optional<Cuenta> cuenta =
                cuentaDAO.buscarPorNumero(numeroCuenta);

        if (cuenta.isPresent()) {

            lblSaldo.setText(
                    String.format(
                            "$%.2f",
                            cuenta.get().getSaldo()
                    )
            );

        } else {

            lblSaldo.setText("No disponible");
        }
    }

    @FXML
    private void realizarRetiro(ActionEvent event) {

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

            double saldoActual =
                    cuenta.get().getSaldo();

            if (monto > saldoActual) {

                lblMensaje.setText(
                        "Fondos insuficientes."
                );

                return;
            }

            double nuevoSaldo =
                    saldoActual - monto;

            boolean actualizado =
                    cuentaDAO.actualizarSaldo(
                            numeroCuenta,
                            nuevoSaldo
                    );

            if (actualizado) {

                Movimiento movimiento = new Movimiento(
                        0,
                        numeroCuenta,
                        TipoMovimiento.RETIRO,
                        monto,
                        null,
                        "Retiro en cajero"
                );

                movimientoDAO.registrar(movimiento);

                lblSaldo.setText(
                        String.format(
                                "$%.2f",
                                nuevoSaldo
                        )
                );

                lblMensaje.setText(
                        "Retiro realizado correctamente."
                );

                txtMonto.clear();

            } else {

                lblMensaje.setText(
                        "No se pudo realizar el retiro."
                );
            }

        } catch (NumberFormatException e) {

            lblMensaje.setText(
                    "Ingrese un monto numérico válido."
            );

        } catch (Exception e) {

            e.printStackTrace();

            lblMensaje.setText(
                    "Error al realizar el retiro."
            );
        }
    }

    @FXML
    private void regresarMenu(ActionEvent event) {

        Stage stage =
                (Stage) txtMonto.getScene().getWindow();

        stage.close();
    }
}