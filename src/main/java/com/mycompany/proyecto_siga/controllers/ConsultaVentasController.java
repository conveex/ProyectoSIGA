/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.proyecto_siga.controllers;

import com.mycompany.proyecto_siga.App;
import com.mycompany.proyecto_siga.dataBase.VistaVentaDAO;
import com.mycompany.proyecto_siga.objects.VistaVenta;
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
public class ConsultaVentasController implements Initializable {

    @FXML
    private Button btnProductos;
    @FXML
    private Button btnVenta;
    @FXML
    private Button btnCompras;
    @FXML
    private ComboBox<String> comboBoxOrden;
    @FXML
    private TableView<VistaVenta> tblVentas;
    @FXML
    private TableColumn<VistaVenta, Integer> campoNumero;
    @FXML
    private TableColumn<VistaVenta, String> campoFecha;
    @FXML
    private TableColumn<VistaVenta, String> campoHora;
    @FXML
    private TableColumn<VistaVenta, String> campoUsuario;
    @FXML
    private TableColumn<VistaVenta, String> campoTransaccion;
    @FXML
    private TableColumn<VistaVenta, String> campoProducto;
    @FXML
    private TableColumn<VistaVenta, Integer> campoCant;
    @FXML
    private TableColumn<VistaVenta, Float> campoPrecio;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        comboBoxOrden.getItems().addAll("Número", "Fecha", "Hora", "Cantidad", "Precio");

        VistaVentaDAO vistaVentaDAO = new VistaVentaDAO();
        List<VistaVenta> vistaVenta = vistaVentaDAO.obtenerTodos();
        campoNumero.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().getNumero()).asObject());
        campoFecha.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getFecha()));
        campoHora.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getHora()));
        campoUsuario.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getUsuario()));
        campoTransaccion.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getTipoVenta()));
        campoProducto.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getProducto()));
        campoCant.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().getCantidad()).asObject());
        campoPrecio.setCellValueFactory(cellData -> new SimpleFloatProperty(cellData.getValue().getPrecio()).asObject());

        tblVentas.setItems(FXCollections.observableArrayList(vistaVenta));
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
    private void eventBtnCompras(ActionEvent event) throws IOException {
        App.setRoot("ConsultaCompras");
    }

    @FXML
    private void eventClickComboBox(MouseEvent event) {
    }

    @FXML
    private void eventComboBox(ActionEvent event) {
        String selectedOption = comboBoxOrden.getSelectionModel().getSelectedItem();

        VistaVentaDAO vistaVentaDAO = new VistaVentaDAO();
        List<VistaVenta> vistaVenta = vistaVentaDAO.obtenerTodos();

        switch (selectedOption) {
            case "Número":
                vistaVenta.sort((a, b) -> Integer.compare(a.getNumero(), b.getNumero()));
                break;
            case "Fecha":
                vistaVenta.sort((a, b) -> a.getFecha().compareTo(b.getFecha()));
                break;
            case "Hora":
                vistaVenta.sort((a, b) -> a.getHora().compareTo(b.getHora()));
                break;
            case "Cantidad":
                vistaVenta.sort((a, b) -> Integer.compare(a.getCantidad(), b.getCantidad()));
                break;
            case "Precio":
                vistaVenta.sort((a, b) -> Float.compare(a.getPrecio(), b.getPrecio()));
                break;
        }

        tblVentas.setItems(FXCollections.observableArrayList(vistaVenta));
    }

    @FXML
    private void eventSortVentas(SortEvent<?> event) {
    }

}
