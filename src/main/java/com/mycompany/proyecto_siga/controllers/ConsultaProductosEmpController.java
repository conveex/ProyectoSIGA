/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.proyecto_siga.controllers;

import com.mycompany.proyecto_siga.App;
import com.mycompany.proyecto_siga.dataBase.ProductoDAO;
import com.mycompany.proyecto_siga.objects.Producto;
import com.mycompany.proyecto_siga.session.UserSession;
import com.mycompany.proyecto_siga.utils.FormatosTexto;
import com.mycompany.proyecto_siga.utils.VentanaEmergenteUtils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.SortEvent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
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
public class ConsultaProductosEmpController implements Initializable {


    @FXML
    private Label lblBienvenida;
    @FXML
    private Button btnHacerVenta;
    @FXML
    private TextField txtBusqueda;
    @FXML
    private TableView<Producto> tblProductos;
    @FXML
    private TableColumn<Producto, String> campoNumero;
    @FXML
    private TableColumn<Producto, String> campoCategoria;
    @FXML
    private TableColumn<Producto, String> campoNombre;
    @FXML
    private Label lblCabeceraProd;
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtStock;
    @FXML
    private TextField txtPrecioVenta;
    @FXML
    private TextField txtCantMin;
    @FXML
    private Label lblUnidad;
    @FXML
    private TextField txtCantMax;
    @FXML
    private ImageView imgProducto;
    @FXML
    private Label lblCodigo;
    @FXML
    private Button btnCerrarSesion;
    /**
     * Initializes the controller class.
     * @param url
     * @param rb
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        lblBienvenida.setText("¡Bienvenido empleado " + UserSession.getUsuarioActivo().getNombre() + "!");
        ProductoDAO productoDAO = new ProductoDAO();
        List<Producto> productos = productoDAO.obtenerTodos();
        campoNombre.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getNombre()));
        campoCategoria.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getCategoria()));
        campoNumero.setCellValueFactory((TableColumn.CellDataFeatures<Producto, String> cellData) -> {
            int index = tblProductos.getItems().indexOf(cellData.getValue()) + 1;
            return new SimpleStringProperty(String.valueOf(index));
        });
        ObservableList<Producto> productosTabla = FXCollections.observableArrayList();
        for (Producto producto : productos) {
            if(producto.isEstado()){
                productosTabla.add(producto);
            }
        }
        tblProductos.setItems(productosTabla);
        FormatosTexto.limitarCaracteres(txtBusqueda, 63);
        FormatosTexto.configAlfabeto(txtBusqueda);
    }    
    
    private void limitarCaracteres(TextField textField, int limite){
        textField.addEventFilter(KeyEvent.KEY_TYPED, event -> {
            if (textField.getText().length() >= limite) {
                event.consume();
            }
        });
    }
    
    @FXML
    private void eventBtnHacerVenta(ActionEvent event) throws IOException {
        App.setRoot("RegistroVenta");
    }

    @FXML
    private void eventTypeBusqueda(KeyEvent event) {
        String busqueda = txtBusqueda.getText().toLowerCase();
        ProductoDAO productoDAO = new ProductoDAO();
        List<Producto> productos = productoDAO.obtenerTodos();
        
        ObservableList<Producto> productosFiltrados = FXCollections.observableArrayList();
        for(Producto producto : productos){
            if(producto.isEstado() && (producto.getNombre().toLowerCase().contains(busqueda) || producto.getCategoria().toLowerCase().contains(busqueda))){
                productosFiltrados.add(producto);
            }
        }
        tblProductos.setItems(productosFiltrados);
    }

    @FXML
    private void eventTblSelectProd(MouseEvent event) {
        Producto productoSeleccionado = tblProductos.getSelectionModel().getSelectedItem();
        if (productoSeleccionado != null) {
            int index = tblProductos.getSelectionModel().getSelectedIndex() + 1;
            ProductoDAO productoDAO = new ProductoDAO();
            lblCabeceraProd.setText("Artículo: #" + index + "          Categoría: " + productoSeleccionado.getCategoria());
            txtNombre.setText(productoSeleccionado.getNombre());
            txtStock.setText(Integer.toString(productoSeleccionado.getStock()));
            txtPrecioVenta.setText(Float.toString(productoSeleccionado.getPrecioVenta()));
            txtCantMin.setText(Integer.toString(productoSeleccionado.getCantidadMinimaAlerta()));
            txtCantMax.setText(Integer.toString(productoSeleccionado.getCantidadMaximaAlerta()));
            lblUnidad.setText("Unidad: " + productoSeleccionado.getUnidad());
            lblCodigo.setText("Código: " + productoSeleccionado.getClave());
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(productoSeleccionado.getImagen());
            Image image = new Image(byteArrayInputStream);
            imgProducto.setImage(image);
            
            if(productoSeleccionado.getStock() > productoSeleccionado.getCantidadMaximaAlerta()){
                VentanaEmergenteUtils.mostrarAlertaStock(productoSeleccionado, productoDAO.obtenerProveedor(productoSeleccionado.getClave()), false);
            } else if(productoSeleccionado.getStock() < productoSeleccionado.getCantidadMinimaAlerta()){
                VentanaEmergenteUtils.mostrarAlertaStock(productoSeleccionado, productoDAO.obtenerProveedor(productoSeleccionado.getClave()), true);
            }
        }
    }

    @FXML
    private void eventSortProductos(SortEvent<?> event) {
    }

    @FXML
    private void eventBtnCerrarSesion(ActionEvent event) throws IOException {
        UserSession.clear();
        App.setRoot("InicioSesion");
    }
}
