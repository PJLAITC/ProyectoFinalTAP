package com.example.proyectofinal.controller;

import com.example.proyectofinal.dao.UsuarioDAO;
import com.example.proyectofinal.dao.UsuarioDAOImpl;
import com.example.proyectofinal.model.Usuario;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Optional;

public class LoginController {

    @FXML
    private TextField txtCuenta;

    @FXML
    private PasswordField txtPin;

    @FXML
    private Label lblMensaje;

    private final UsuarioDAO usuarioDAO = new UsuarioDAOImpl();

    @FXML
    private void iniciarSesion(ActionEvent event) {

        String numeroCuenta = txtCuenta.getText().trim();
        String pin = txtPin.getText().trim();

        if (numeroCuenta.isEmpty() || pin.isEmpty()) {
            lblMensaje.setText("Ingrese la cuenta y el PIN.");
            return;
        }

        Optional<Usuario> usuario = usuarioDAO.buscarPorCuentaYPin(
                numeroCuenta,
                pin
        );

        if (usuario.isPresent()) {

            try {
                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("/com/example/proyectofinal/view/menu.fxml")
                );

                Parent root = loader.load();

                MenuController controller = loader.getController();

                controller.setUsuario(usuario.get());
                controller.setNumeroCuenta(numeroCuenta);

                Stage stage = (Stage) txtCuenta.getScene().getWindow();

                stage.setScene(new Scene(root));
                stage.setTitle("Cajero Automático");
                stage.show();

            } catch (IOException e) {
                e.printStackTrace();
                lblMensaje.setText("No se pudo abrir el menú.");
            }

        } else {
            lblMensaje.setText("Cuenta o PIN incorrectos.");
        }
    }

    @FXML
    private void limpiarCampos(ActionEvent event) {
        txtCuenta.clear();
        txtPin.clear();
        lblMensaje.setText("");
    }
}