/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.proyecto_siga.controllers;

import com.mycompany.proyecto_siga.App;
import com.mycompany.proyecto_siga.dataBase.UsuarioDAO;
import com.mycompany.proyecto_siga.objects.Usuario;
import com.mycompany.proyecto_siga.session.UserSession;
import com.mycompany.proyecto_siga.utils.FormatosTexto;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;

/**
 * FXML Controller class
 *
 * @author salut
 */
public class InicioSesionController implements Initializable {

    @FXML
    private Label lblError;
    @FXML
    private TextField txtUsuario;
    @FXML
    private PasswordField txtContra;
    @FXML
    private Button btnIngreso;

    /**
     * Initializes the controller class.
     *
     * @param url
     * @param rb
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        FormatosTexto.limitarCaracteres(txtUsuario, 20);
        FormatosTexto.limitarCaracteres(txtContra, 20);
    }

    private boolean validarEntrada(String usuario, String contra) {
        if (usuario.length() < 3 || usuario.length() > 20) {
            return false;
        }
        if (contra.length() < 4 || contra.length() > 20) {
            return false;
        }
        if (!usuario.matches("[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ ]+")) {
            return false; // Letras, números, tildes y espacios
        }
        if (!contra.matches("[a-zA-Z0-9@#$%^&+=._{}]+")) {
            return false;
        }
        return true;
    }

    @FXML
    private void eventKeyTypedUsuario(KeyEvent event) {
        lblError.setVisible(false);
    }

    @FXML
    private void eventKeyTypedContra(KeyEvent event) {
        lblError.setVisible(false);
    }

    @FXML
    private void eventBtnAction(ActionEvent event) throws IOException {
        String usuario = txtUsuario.getText();
        String contra = txtContra.getText();
        if (!validarEntrada(usuario, contra)) {
            lblError.setText("Entrada inválida.");
            lblError.setVisible(true);
            txtUsuario.setText("");
            txtContra.setText("");
            return;
        }
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        Usuario usuarioBD = usuarioDAO.obtenerTodos().stream().filter(u -> u.getNombre().equals(usuario) && u.getContra().equals(contra)).findFirst().orElse(null);
        if (usuarioBD != null) {
            UserSession.setUsuarioActivo(usuarioBD);
            if (usuarioBD.isPermisos()) {
                App.setRoot("ConsultaProductosAdmin");
            } else {
                App.setRoot("ConsultaProductosEmp");
            }
        } else {
            lblError.setText("Credenciales no válidas.");
            lblError.setVisible(true);
            txtUsuario.setText("");
            txtContra.setText("");
        }
    }
}
