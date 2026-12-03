package com.example.proyectofinal.controller;

import com.example.proyectofinal.dao.MovimientoDAO;
import com.example.proyectofinal.dao.MovimientoDAOImpl;
import com.example.proyectofinal.model.Movimiento;
import com.example.proyectofinal.view.MainApp;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 * Controlador de la ventana de historial de movimientos
 *
 * <p>Obtiene los movimientos asociados a una cuenta y los
 * presenta en una tabla</p>
 */

public class MovimientosController {

    @FXML
    private TableView<Movimiento> tablaMovimientos;

    @FXML
    private TableColumn<Movimiento, LocalDateTime> colFecha;

    @FXML
    private TableColumn<Movimiento, String> colTipo;

    @FXML
    private TableColumn<Movimiento, Double> colMonto;

    @FXML
    private TableColumn<Movimiento, String> colDescripcion;

    private String numeroCuenta;
    private final MovimientoDAO movimientoDAO = new MovimientoDAOImpl();

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
        cargarMovimientos();
    }

    private void cargarMovimientos() {
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fecha"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colMonto.setCellValueFactory(new PropertyValueFactory<>("monto"));
        colDescripcion.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
        List<Movimiento> movimientos = movimientoDAO.listarPorCuenta(numeroCuenta);
        ObservableList<Movimiento> lista = FXCollections.observableArrayList(movimientos);
        tablaMovimientos.setItems(lista);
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