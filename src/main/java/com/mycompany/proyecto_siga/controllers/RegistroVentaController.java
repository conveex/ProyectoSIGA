/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.proyecto_siga.controllers;

import com.mycompany.proyecto_siga.App;
import com.mycompany.proyecto_siga.dataBase.ProductoDAO;
import com.mycompany.proyecto_siga.dataBase.VentaDAO;
import com.mycompany.proyecto_siga.objects.Producto;
import com.mycompany.proyecto_siga.objects.Venta;
import com.mycompany.proyecto_siga.session.UserSession;
import com.mycompany.proyecto_siga.utils.FormatosTexto;
import com.mycompany.proyecto_siga.utils.VentanaEmergenteUtils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.URL;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;

import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

/**
 * FXML Controller class
 *
 * @author salut
 */
public class RegistroVentaController implements Initializable {

    @FXML
    private Button btnVolver;
    @FXML
    private TextField txtCodigo;
    @FXML
    private Label lblError;
    @FXML
    private Label lblNombre;
    @FXML
    private Label lblStock;
    @FXML
    private Label lblPrecioVenta;
    @FXML
    private Label lblCantMin;
    @FXML
    private Label lblCantMax;
    @FXML
    private Label lblUnidad;
    @FXML
    private ImageView imgProd;
    @FXML
    private Label lblCodigo;
    @FXML
    private TextField txtCantidad;
    @FXML
    private ComboBox<String> cBoxTipo;
    @FXML
    private Button btnRegistro;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        txtCantidad.setDisable(true);
        cBoxTipo.setDisable(true);
        btnRegistro.setDisable(true);
        ObservableList<String> transacciones = FXCollections.observableArrayList(
                "Efectivo",
                "Tarjeta",
                "Transferencia",
                "Otro"
        );
        cBoxTipo.setItems(transacciones);
        FormatosTexto.limitarCaracteres(txtCodigo, 10);
        FormatosTexto.configSoloNumeros(txtCodigo);
        FormatosTexto.limitarCaracteres(txtCantidad, 5);
        FormatosTexto.configSoloNumeros(txtCantidad);
    }

    @FXML
    private void eventBtnVolver(ActionEvent event) throws IOException {
        if (UserSession.getUsuarioActivo().isPermisos()) {
            App.setRoot("ConsultaProductosAdmin");
        } else {
            App.setRoot("ConsultaProductosEmp");
        }
    }

    @FXML
    private void eventActionTxtCodigo(ActionEvent event) {
    }

    @FXML
    private void eventTypeTxtCodigo(KeyEvent event) {
        System.out.println("evento de tecla en codigo");
        if(txtCodigo.getText().equals("")){ return; }
        ProductoDAO productoDAO = new ProductoDAO();
        if (productoDAO.obtenerPorId(Integer.parseInt(txtCodigo.getText())) != null) {
            Producto producto = productoDAO.obtenerPorId(Integer.parseInt(txtCodigo.getText()));
            if (producto.isEstado()) {
                lblNombre.setText("Nombre: " + producto.getNombre());
                lblStock.setText("Stock: " + producto.getStock());
                lblPrecioVenta.setText("Precio de venta: $" + producto.getPrecioVenta());
                lblCantMin.setText("Cantidad mínima de alerta: " + producto.getCantidadMinimaAlerta());
                lblCantMax.setText("Cantidad máxima de alerta: " + producto.getCantidadMaximaAlerta());
                lblUnidad.setText("Unidad: " + producto.getUnidad());
                lblCodigo.setText("Código: " + producto.getClave());
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(producto.getImagen());
                Image image = new Image(byteArrayInputStream);
                imgProd.setImage(image);
                txtCantidad.setDisable(false);
                cBoxTipo.setDisable(false);
                btnRegistro.setDisable(false);

                if (producto.getStock() > producto.getCantidadMaximaAlerta()) {
                    VentanaEmergenteUtils.mostrarAlertaStock(producto, productoDAO.obtenerProveedor(producto.getClave()), false);
                } else if (producto.getStock() < producto.getCantidadMinimaAlerta()) {
                    VentanaEmergenteUtils.mostrarAlertaStock(producto, productoDAO.obtenerProveedor(producto.getClave()), true);
                }

            }

        } else {
            lblNombre.setText("Nombre: ");
            lblStock.setText("Stock: ");
            lblPrecioVenta.setText("Precio de venta: $");
            lblCantMin.setText("Cantidad mínima de alerta: ");
            lblCantMax.setText("Cantidad máxima de alerta: ");
            lblUnidad.setText("Unidad: ");
            lblCodigo.setText("Código: ");
            Image image = new Image("/images/image_placeholder.png");
            imgProd.setImage(image);
            txtCantidad.setDisable(true);
            cBoxTipo.setDisable(true);
            btnRegistro.setDisable(true);
        }
    }

    @FXML
    private void eventActionTxtCantidad(ActionEvent event) {
    }

    @FXML
    private void eventTypeTxtCantidad(KeyEvent event) {
    }

    private boolean esCampoInvalido(String campo) {
        return campo == null || campo.trim().isEmpty();
    }
    
    @FXML
    private void eventBtnRegistro(ActionEvent event) {
        ProductoDAO productoDAO = new ProductoDAO();
        VentaDAO ventaDAO = new VentaDAO();
        
        if(esCampoInvalido(txtCodigo.getText()) || esCampoInvalido(txtCantidad.getText()) || cBoxTipo.getValue() == null){
            VentanaEmergenteUtils.mostrarVentanaEmergente("Llena todos los campos para continuar.");
            return;
        }
        
        Producto producto = productoDAO.obtenerPorId(Integer.parseInt(txtCodigo.getText()));

        ZoneId zonaCiudadMexico = ZoneId.of("America/Mexico_City");

        ZonedDateTime ahora = ZonedDateTime.now(zonaCiudadMexico);

        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yy");
        String fechaFormateada = ahora.format(formatoFecha);

        DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm");
        String horaFormateada = ahora.format(formatoHora);

        if(Integer.parseInt(txtCantidad.getText()) == 0){
            VentanaEmergenteUtils.mostrarVentanaEmergente("La cantidad vendida no puede ser cero.");
            txtCantidad.setText("");
            return;
        }
        
        if(Integer.parseInt(txtCantidad.getText()) > producto.getStock()){
            VentanaEmergenteUtils.mostrarVentanaEmergente("La cantidad vendida no puede ser mayor al stock actual.");
            txtCantidad.setText("");
            return;
        }
        
        Venta venta = new Venta(
                fechaFormateada,
                horaFormateada,
                cBoxTipo.getValue(),
                Integer.parseInt(txtCantidad.getText()),
                UserSession.getUsuarioActivo().getClave(),
                Integer.parseInt(txtCodigo.getText())
        );
        
        producto.setStock(producto.getStock() - Integer.parseInt(txtCantidad.getText()));
        productoDAO.actualizar(producto);
        ventaDAO.insertar(venta);

        txtCodigo.setText("");
        lblNombre.setText("Nombre: ");
        lblStock.setText("Stock: ");
        lblPrecioVenta.setText("Precio de venta: $");
        lblCantMin.setText("Cantidad mínima de alerta: ");
        lblCantMax.setText("Cantidad máxima de alerta: ");
        lblUnidad.setText("Unidad: ");
        lblCodigo.setText("Código: ");
        Image image = new Image("/images/image_placeholder.png");
        imgProd.setImage(image);
        txtCantidad.setDisable(true);
        cBoxTipo.setDisable(true);
        btnRegistro.setDisable(true);
        cBoxTipo.setValue(null);
        txtCantidad.setText("");

        VentanaEmergenteUtils.mostrarVentanaEmergente("Venta registrada con éxito.");

        if (producto.getStock() > producto.getCantidadMaximaAlerta()) {
            VentanaEmergenteUtils.mostrarAlertaStock(producto, productoDAO.obtenerProveedor(producto.getClave()), false);
        } else if (producto.getStock() < producto.getCantidadMinimaAlerta()) {
            VentanaEmergenteUtils.mostrarAlertaStock(producto, productoDAO.obtenerProveedor(producto.getClave()), true);
        }

    }

    @FXML
    private void eventShowBoxTipo(Event event) {
    }

    @FXML
    private void eventClickBoxTipo(MouseEvent event) {
    }

    @FXML
    private void eventBoxTipo(ActionEvent event) {
    }
}
