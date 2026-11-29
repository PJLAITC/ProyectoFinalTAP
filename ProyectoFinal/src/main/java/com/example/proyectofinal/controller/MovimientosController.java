package com.example.proyectofinal.controller;

import com.example.proyectofinal.dao.MovimientoDAO;
import com.example.proyectofinal.dao.MovimientoDAOImpl;
import com.example.proyectofinal.model.Movimiento;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import java.util.List;

public class MovimientosController {

    @FXML
    private TableView<Movimiento> tablaMovimientos;

    @FXML
    private TableColumn<Movimiento, String> colFecha;

    @FXML
    private TableColumn<Movimiento, String> colTipo;

    @FXML
    private TableColumn<Movimiento, Double> colMonto;

    @FXML
    private TableColumn<Movimiento, String> colDescripcion;

    private String numeroCuenta;

    private final MovimientoDAO movimientoDAO =
            new MovimientoDAOImpl();

    public void setNumeroCuenta(String numeroCuenta) {

        this.numeroCuenta = numeroCuenta;

        cargarMovimientos();
    }

    private void cargarMovimientos() {

        List<Movimiento> movimientos =
                movimientoDAO.listarPorCuenta(numeroCuenta);

        ObservableList<Movimiento> lista =
                FXCollections.observableArrayList(
                        movimientos
                );

        tablaMovimientos.setItems(lista);
    }

    @FXML
    private void regresarMenu(ActionEvent event) {

        Stage stage =
                (Stage) tablaMovimientos.getScene().getWindow();

        stage.close();
    }
}