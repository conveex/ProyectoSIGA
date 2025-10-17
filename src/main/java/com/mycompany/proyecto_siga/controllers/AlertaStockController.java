package com.mycompany.proyecto_siga.controllers;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */


import com.mycompany.proyecto_siga.objects.Producto;
import com.mycompany.proyecto_siga.objects.Proveedor;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
/**
 * FXML Controller class
 *
 * @author salut
 */
public class AlertaStockController implements Initializable {


    @FXML
    private Button btnHacerVenta;
    @FXML
    private Label lblTextoPrincipal;
    @FXML
    private Label lblProvContacto1;
    @FXML
    private Label lblProvContacto2;
    @FXML
    private Label lblStock;
    @FXML
    private Label lblContacto;
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
    public void setTexto(Producto producto, Proveedor proveedor, boolean esBajo){
        if(esBajo){
            lblTextoPrincipal.setText("El producto: " + producto.getCategoria() + " - " + producto.getNombre() + " tiene stock bajo se recomienda reabastecer.");
            lblProvContacto1.setText("Correo: " + proveedor.getCorreo());
            lblProvContacto2.setText("Teléfono: " + proveedor.getTelefono());
            lblStock.setText("Stock actual: " + producto.getStock());
        } else {
            lblTextoPrincipal.setText("El producto: " + producto.getCategoria() + " - " + producto.getNombre() + " tiene stock alto se recomienda dejar de reabastecer.");
            lblContacto.setText("");
            lblProvContacto1.setText("");
            lblProvContacto2.setText("");
            lblStock.setText("Stock actual: " + producto.getStock());
        }
        
    }
    
    @FXML
    private void eventBtnHacerVenta(ActionEvent event) {
        Stage stage = (Stage) btnHacerVenta.getScene().getWindow();
        stage.close();
    }

}
