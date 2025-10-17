/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.proyecto_siga.controllers;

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
public class VentanaEmergenteController implements Initializable {


    @FXML
    private Label lblTextoPrincipal;
    @FXML
    private Button btnCerrar;
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
    /**
     * Método para configurar el texto principal de la ventana emergente.
     *
     * @param texto El texto que se mostrará en el label.
     */
    public void setTextoPrincipal(String texto) {
        lblTextoPrincipal.setText(texto);
    }
    
    @FXML
    private void eventBtnCerrar(ActionEvent event) {
        // Obtén la ventana actual y ciérrala
        Stage stage = (Stage) btnCerrar.getScene().getWindow();
        stage.close();
    }

}
