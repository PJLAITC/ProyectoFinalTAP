package com.example.proyectofinal.controller;

import com.example.proyectofinal.dao.UsuarioDAO;
import com.example.proyectofinal.dao.UsuarioDAOImpl;
import com.example.proyectofinal.dao.CuentaDAO;
import com.example.proyectofinal.dao.CuentaDAOImpl;
import com.example.proyectofinal.model.Usuario;
import com.example.proyectofinal.model.Cuenta;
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
import java.util.List;
import java.util.Optional;

/**
 * Controlador de la ventana de inicio de sesion
 *
 * <p>Gestiona la captura de las credenciales introducidas por
 * el usuario, realiza el proceso de autenticación y permite
 * acceder al sistema cuando las credenciales son validas</p>
 */

public class LoginController {

    @FXML
    private TextField txtCuenta;

    @FXML
    private PasswordField txtPin;

    @FXML
    private Label lblMensaje;

    private final UsuarioDAO usuarioDAO = new UsuarioDAOImpl();
    private final CuentaDAO cuentaDAO = new CuentaDAOImpl();

    @FXML
    private void iniciarSesion(ActionEvent event) {

        String nombre = txtCuenta.getText().trim();
        String password = txtPin.getText().trim();
        String passwordHash = com.example.proyectofinal.model.SeguridadUtil.sha1(password);

        if (nombre.isEmpty() || password.isEmpty()) {
            lblMensaje.setText("Ingresa usuario y contraseña");
            return;
        }

        Optional<Usuario> resultado = usuarioDAO.buscarPorNombreYPassword(nombre, passwordHash);

        if (resultado.isEmpty()) {
            lblMensaje.setText("Usuario o contraseña incorrectos");
            return;
        }

        Usuario usuario = resultado.get();
        List<Cuenta> cuentas = cuentaDAO.listarPorUsuario(usuario.getId());

        if (cuentas == null || cuentas.isEmpty()) {
            lblMensaje.setText("Este usuario no tiene cuentas bancarias");
            return;
        }
        Cuenta cuenta = cuentas.get(0);
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/proyectofinal/view/menu.fxml"));
            Parent root = loader.load();
            MenuController controller = loader.getController();
            controller.setUsuario(usuario);
            controller.setNumeroCuenta(cuenta.getNumeroCuenta());
            Stage stage = (Stage) txtCuenta.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Cajero Automatico");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            lblMensaje.setText("No se pudo abrir el menu");
        }
    }

    @FXML
    private void limpiarCampos(ActionEvent event) {
        txtCuenta.clear();
        txtPin.clear();
        lblMensaje.setText("");
    }
}
