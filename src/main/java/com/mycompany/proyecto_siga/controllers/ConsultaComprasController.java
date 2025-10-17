/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.proyecto_siga.controllers;

import com.mycompany.proyecto_siga.App;
import com.mycompany.proyecto_siga.dataBase.VistaCompraDAO;
import com.mycompany.proyecto_siga.objects.VistaCompra;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.beans.property.SimpleFloatProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;

import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.SortEvent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.input.MouseEvent;

/**
 * FXML Controller class
 *
 * @author salut
 */
public class ConsultaComprasController implements Initializable {

    @FXML
    private Button btnProductos;
    @FXML
    private Button btnVenta;
    @FXML
    private Button btnVentas;
    @FXML
    private ComboBox<String> comboBoxOrden;
    @FXML
    private TableView<VistaCompra> tblCompras;
    @FXML
    private TableColumn<VistaCompra, Integer> campoNumero;
    @FXML
    private TableColumn<VistaCompra, String> campoFecha;
    @FXML
    private TableColumn<VistaCompra, String> campoHora;
    @FXML
    private TableColumn<VistaCompra, String> campoProv;
    @FXML
    private TableColumn<VistaCompra, String> campoTransaccion;
    @FXML
    private TableColumn<VistaCompra, String> campoProd;
    @FXML
    private TableColumn<VistaCompra, Integer> campoCant;
    @FXML
    private TableColumn<VistaCompra, Float> campoCosto;

    /**
     * Initializes the controller class.
     *
     * @param url
     * @param rb
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        comboBoxOrden.getItems().addAll("Número", "Fecha", "Hora", "Cantidad", "Costo");

        VistaCompraDAO vistaCompraDAO = new VistaCompraDAO();
        List<VistaCompra> vistaCompra = vistaCompraDAO.obtenerTodos();
        campoNumero.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().getNumero()).asObject());
        campoFecha.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getFecha()));
        campoHora.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getHora()));
        campoProv.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getProveedor()));
        campoTransaccion.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getTipoCompra()));
        campoProd.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getProducto()));
        campoCant.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().getCantidad()).asObject());
        campoCosto.setCellValueFactory(cellData -> new SimpleFloatProperty(cellData.getValue().getCosto()).asObject());

        tblCompras.setItems(FXCollections.observableArrayList(vistaCompra));

    }

    @FXML
    private void eventBtnProductos(ActionEvent event) throws IOException {
        App.setRoot("ConsultaProductosAdmin");
    }

    @FXML
    private void eventBtnVenta(ActionEvent event) throws IOException {
        App.setRoot("RegistroVenta");
    }

    @FXML
    private void eventBtnVentas(ActionEvent event) throws IOException {
        App.setRoot("ConsultaVentas");
    }

    @FXML
    private void eventClickComboBox(MouseEvent event) {
    }

    @FXML
    private void eventComboBox(ActionEvent event) {
        String selectedOption = comboBoxOrden.getSelectionModel().getSelectedItem();

        VistaCompraDAO vistaCompraDAO = new VistaCompraDAO();
        List<VistaCompra> vistaCompra = vistaCompraDAO.obtenerTodos();

        switch (selectedOption) {
            case "Número":
                vistaCompra.sort((a, b) -> Integer.compare(a.getNumero(), b.getNumero()));
                break;
            case "Fecha":
                vistaCompra.sort((a, b) -> a.getFecha().compareTo(b.getFecha()));
                break;
            case "Hora":
                vistaCompra.sort((a, b) -> a.getHora().compareTo(b.getHora()));
                break;
            case "Cantidad":
                vistaCompra.sort((a, b) -> Integer.compare(a.getCantidad(), b.getCantidad()));
                break;
            case "Costo":
                vistaCompra.sort((a, b) -> Float.compare(a.getCosto(), b.getCosto()));
                break;
        }

        tblCompras.setItems(FXCollections.observableArrayList(vistaCompra));
    }

    @FXML
    private void eventSortCompras(SortEvent<?> event) {
    }

}
