/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.proyecto_siga.controllers;

import com.mycompany.proyecto_siga.App;
import com.mycompany.proyecto_siga.dataBase.CompraDAO;
import com.mycompany.proyecto_siga.dataBase.ProductoDAO;
import com.mycompany.proyecto_siga.objects.Compra;
import com.mycompany.proyecto_siga.objects.Producto;
import com.mycompany.proyecto_siga.objects.Proveedor;
import com.mycompany.proyecto_siga.session.UserSession;
import com.mycompany.proyecto_siga.utils.FormatosTexto;
import com.mycompany.proyecto_siga.utils.VentanaEmergenteUtils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.URL;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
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
public class ConsultaProductosAdminController implements Initializable {

    @FXML
    private Label lblBienvenida;
    @FXML
    private Button btnHacerVenta;
    @FXML
    private Button btnVerCompras;
    @FXML
    private Button btnVerVentas;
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
    private Label lblError;
    @FXML
    private Label lblCabeceraProd;
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtStock;
    @FXML
    private TextField txtPrecioCompra;
    @FXML
    private TextField txtPrecioVenta;
    @FXML
    private TextField txtCantMin;
    @FXML
    private TextField txtCantMax;
    @FXML
    private Label lblUnidad;
    @FXML
    private Label lblVentasTotales;
    @FXML
    private Label lblComprasTotales;
    @FXML
    private ImageView imgProducto;
    @FXML
    private Label lblCodigo;
    @FXML
    private Label lblProveedor;
    @FXML
    private Button btnAgregarProd;
    @FXML
    private Button btnActualizar;
    @FXML
    private Button btnEliminar;
    @FXML
    private Button btnCerrarSesion;

    /**
     * Initializes the controller class.
     *
     * @param url
     * @param rb
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        lblBienvenida.setText("¡Bienvenido administrador " + UserSession.getUsuarioActivo().getNombre() + "!");
        btnActualizar.setDisable(true);
        btnEliminar.setDisable(true);
        cargaTabla();
        FormatosTexto.limitarCaracteres(txtNombre, 63);
        FormatosTexto.limitarCaracteres(txtStock, 5);
        FormatosTexto.limitarCaracteres(txtPrecioCompra, 8);
        FormatosTexto.limitarCaracteres(txtPrecioVenta, 8);
        FormatosTexto.limitarCaracteres(txtCantMin, 5);
        FormatosTexto.limitarCaracteres(txtCantMax, 5);
        FormatosTexto.limitarCaracteres(txtBusqueda, 63);
        FormatosTexto.configAlfabeto(txtNombre);
        FormatosTexto.configAlfabeto(txtBusqueda);
        FormatosTexto.configSoloNumeros(txtStock);
        FormatosTexto.configSoloNumeros(txtCantMin);
        FormatosTexto.configSoloNumeros(txtCantMax);
        FormatosTexto.configNumerosFlotantes(txtPrecioCompra);
        FormatosTexto.configNumerosFlotantes(txtPrecioVenta);
    }

    private void cargaTabla() {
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
            if (producto.isEstado()) {
                productosTabla.add(producto);
            }
        }
        tblProductos.setItems(productosTabla);
    }

    @FXML
    private void eventBtnHacerVenta(ActionEvent event) throws IOException {
        App.setRoot("RegistroVenta");
    }

    @FXML
    private void eventBtnVerCompras(ActionEvent event) throws IOException {
        App.setRoot("ConsultaCompras");
    }

    @FXML
    private void eventBtnVerVentas(ActionEvent event) throws IOException {
        App.setRoot("ConsultaVentas");
    }

    @FXML
    private void eventTypeBusqueda(KeyEvent event) {
        String busqueda = txtBusqueda.getText().toLowerCase();
        ProductoDAO productoDAO = new ProductoDAO();
        List<Producto> productos = productoDAO.obtenerTodos();

        ObservableList<Producto> productosFiltrados = FXCollections.observableArrayList();
        for (Producto producto : productos) {
            if (producto.isEstado() && (producto.getNombre().toLowerCase().contains(busqueda) || producto.getCategoria().toLowerCase().contains(busqueda))) {
                productosFiltrados.add(producto);
            }
        }
        tblProductos.setItems(productosFiltrados);
    }

    @FXML
    private void eventTblSelectProd(MouseEvent event) {
        Producto productoSeleccionado = tblProductos.getSelectionModel().getSelectedItem();
        if (productoSeleccionado != null) {
            btnActualizar.setDisable(false);
            btnEliminar.setDisable(false);
            ProductoDAO productoDAO = new ProductoDAO();
            int index = tblProductos.getSelectionModel().getSelectedIndex() + 1;
            lblCabeceraProd.setText("Artículo: #" + index + "          Categoría: " + productoSeleccionado.getCategoria());
            txtNombre.setText(productoSeleccionado.getNombre());
            txtNombre.editableProperty().set(true);
            txtStock.setText(Integer.toString(productoSeleccionado.getStock()));
            txtStock.editableProperty().set(true);
            txtPrecioCompra.setText(Float.toString(productoSeleccionado.getPrecioCompra()));
            txtPrecioCompra.editableProperty().set(true);
            txtPrecioVenta.setText(Float.toString(productoSeleccionado.getPrecioVenta()));
            txtPrecioVenta.editableProperty().set(true);
            txtCantMin.setText(Integer.toString(productoSeleccionado.getCantidadMinimaAlerta()));
            txtCantMin.editableProperty().set(true);
            txtCantMax.setText(Integer.toString(productoSeleccionado.getCantidadMaximaAlerta()));
            txtCantMax.editableProperty().set(true);
            lblUnidad.setText("Unidad: " + productoSeleccionado.getUnidad());
            lblCodigo.setText("Código: " + productoSeleccionado.getClave());
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(productoSeleccionado.getImagen());
            Image image = new Image(byteArrayInputStream);
            imgProducto.setImage(image);
            lblVentasTotales.setText("Ventas totales en últimos dos años: " + productoDAO.obtenerVentasTotales(productoSeleccionado.getClave()));
            lblComprasTotales.setText("Compras totales en últimos dos años: " + productoDAO.obtenerComprasTotales(productoSeleccionado.getClave()));
            lblProveedor.setText("Proveedor: " + productoDAO.obtenerProveedor(productoSeleccionado.getClave()).getNombre());

            if (productoSeleccionado.getStock() > productoSeleccionado.getCantidadMaximaAlerta()) {
                VentanaEmergenteUtils.mostrarAlertaStock(productoSeleccionado, productoDAO.obtenerProveedor(productoSeleccionado.getClave()), false);
            } else if (productoSeleccionado.getStock() < productoSeleccionado.getCantidadMinimaAlerta()) {
                VentanaEmergenteUtils.mostrarAlertaStock(productoSeleccionado, productoDAO.obtenerProveedor(productoSeleccionado.getClave()), true);
            }
        }

    }

    @FXML
    private void eventSortProductos(SortEvent<?> event) {
    }

    @FXML
    private void eventBtnAgregarProd(ActionEvent event) throws IOException {
        App.setRoot("AgregarProducto");
    }

    private boolean esCampoInvalido(String campo) {
        return campo == null || campo.trim().isEmpty();
    }

    private void reiniciarCampos(Producto productoSeleccionado) {
        txtNombre.setText(productoSeleccionado.getNombre());
        txtStock.setText(String.valueOf(productoSeleccionado.getStock()));
        txtPrecioCompra.setText(String.valueOf(productoSeleccionado.getPrecioCompra()));
        txtPrecioVenta.setText(String.valueOf(productoSeleccionado.getPrecioVenta()));
        txtCantMin.setText(String.valueOf(productoSeleccionado.getCantidadMinimaAlerta()));
        txtCantMax.setText(String.valueOf(productoSeleccionado.getCantidadMaximaAlerta()));
    }

    @FXML
    private void eventBtnActualizar(ActionEvent event) {

        Producto productoSeleccionado = tblProductos.getSelectionModel().getSelectedItem();
        int index = tblProductos.getSelectionModel().getSelectedIndex() + 1;

        if (productoSeleccionado == null) {
            VentanaEmergenteUtils.mostrarVentanaEmergente("Por favor, selecciona un producto de la tabla.");
            return;
        }

        if (esCampoInvalido(txtNombre.getText()) || esCampoInvalido(txtStock.getText())
                || esCampoInvalido(txtPrecioCompra.getText()) || esCampoInvalido(txtPrecioVenta.getText())
                || esCampoInvalido(txtCantMin.getText()) || esCampoInvalido(txtCantMax.getText())) {
            VentanaEmergenteUtils.mostrarVentanaEmergente("Por favor, completa todos los campos correctamente.");
            reiniciarCampos(productoSeleccionado);
            return;
        }
        
        if(Float.parseFloat(txtPrecioCompra.getText()) <= 0 || Float.parseFloat(txtPrecioVenta.getText()) <= 0
                || Integer.parseInt(txtCantMin.getText()) <= 0 || Integer.parseInt(txtCantMax.getText()) <= 0){
            VentanaEmergenteUtils.mostrarVentanaEmergente("Los precios y cantidades de alerta deben de ser mayores a cero.");
            reiniciarCampos(productoSeleccionado);
            return;
        }
        
        if(Float.parseFloat(txtPrecioCompra.getText()) - Float.parseFloat(txtPrecioVenta.getText()) > -1){
            VentanaEmergenteUtils.mostrarVentanaEmergente("La ganancia de venta de producto debe de ser mayor a $1.00.");
            reiniciarCampos(productoSeleccionado);
            return;
        } else if(Integer.parseInt(txtCantMin.getText()) - Integer.parseInt(txtCantMax.getText()) > -10){
            VentanaEmergenteUtils.mostrarVentanaEmergente("La cantidad minima de alerta debe de ser menor por minimo 10 unidades a la maxima.");
            reiniciarCampos(productoSeleccionado);
            return;
        }
        
        
        
        ProductoDAO productoDAO = new ProductoDAO();
        Producto producto = new Producto(
                productoSeleccionado.getClave(),
                txtNombre.getText(),
                productoSeleccionado.getCategoria(),
                Integer.parseInt(txtCantMin.getText()),
                Integer.parseInt(txtCantMax.getText()),
                Integer.parseInt(txtStock.getText()),
                Float.parseFloat(txtPrecioCompra.getText()),
                Float.parseFloat(txtPrecioVenta.getText()),
                productoSeleccionado.getImagen(),
                productoSeleccionado.getUnidad(),
                productoSeleccionado.isEstado()
        );
        
        if (producto.getStock() > productoDAO.obtenerPorId(producto.getClave()).getStock()) {
            //SE AUMENTO EL STOCK
            CompraDAO compraDAO = new CompraDAO();
            Proveedor proveedor = compraDAO.obtenerProveedorCompraDesdeProducto(producto.getClave());
            Compra compraD = compraDAO.obtenerPorIdProducto(producto.getClave());

            ZoneId zonaCiudadMexico = ZoneId.of("America/Mexico_City");

            ZonedDateTime ahora = ZonedDateTime.now(zonaCiudadMexico);

            DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yy");
            String fechaFormateada = ahora.format(formatoFecha);

            DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm");
            String horaFormateada = ahora.format(formatoHora);

            Compra compra = new Compra(
                    fechaFormateada,
                    horaFormateada,
                    compraD.getTipo(),
                    producto.getStock() - productoDAO.obtenerPorId(producto.getClave()).getStock(),
                    UserSession.getUsuarioActivo().getClave(),
                    proveedor.getClave(),
                    producto.getClave()
            );

            compraDAO.insertar(compra);

        }

        if (productoDAO.actualizar(producto)) {
            cargaTabla();
            lblCabeceraProd.setText("Artículo: #" + index + "          Categoría: " + productoSeleccionado.getCategoria());
            txtNombre.setText(productoDAO.obtenerPorId(producto.getClave()).getNombre());
            txtNombre.editableProperty().set(true);
            txtStock.setText(Integer.toString(productoDAO.obtenerPorId(producto.getClave()).getStock()));
            txtStock.editableProperty().set(true);
            txtPrecioCompra.setText(Float.toString(productoDAO.obtenerPorId(producto.getClave()).getPrecioCompra()));
            txtPrecioCompra.editableProperty().set(true);
            txtPrecioVenta.setText(Float.toString(productoDAO.obtenerPorId(producto.getClave()).getPrecioVenta()));
            txtPrecioVenta.editableProperty().set(true);
            txtCantMin.setText(Integer.toString(productoDAO.obtenerPorId(producto.getClave()).getCantidadMinimaAlerta()));
            txtCantMin.editableProperty().set(true);
            txtCantMax.setText(Integer.toString(productoDAO.obtenerPorId(producto.getClave()).getCantidadMaximaAlerta()));
            txtCantMax.editableProperty().set(true);
            lblUnidad.setText("Unidad: " + productoSeleccionado.getUnidad());
            lblCodigo.setText("Código: " + productoSeleccionado.getClave());
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(productoSeleccionado.getImagen());
            Image image = new Image(byteArrayInputStream);
            imgProducto.setImage(image);
            lblVentasTotales.setText("Ventas totales en últimos dos años: " + productoDAO.obtenerVentasTotales(productoSeleccionado.getClave()));
            lblComprasTotales.setText("Compras totales en últimos dos años: " + productoDAO.obtenerComprasTotales(productoSeleccionado.getClave()));
            lblProveedor.setText("Proveedor: " + productoDAO.obtenerProveedor(productoSeleccionado.getClave()).getNombre());
            VentanaEmergenteUtils.mostrarVentanaEmergente("El producto fue actualizado correctamente.");
            if (productoDAO.obtenerPorId(producto.getClave()).getStock() > productoDAO.obtenerPorId(producto.getClave()).getCantidadMaximaAlerta()) {
                VentanaEmergenteUtils.mostrarAlertaStock(productoDAO.obtenerPorId(producto.getClave()), productoDAO.obtenerProveedor(productoSeleccionado.getClave()), false);
            } else if (productoDAO.obtenerPorId(producto.getClave()).getStock() < productoDAO.obtenerPorId(producto.getClave()).getCantidadMinimaAlerta()) {
                VentanaEmergenteUtils.mostrarAlertaStock(productoDAO.obtenerPorId(producto.getClave()), productoDAO.obtenerProveedor(productoSeleccionado.getClave()), true);
            }
        } else {
            VentanaEmergenteUtils.mostrarVentanaEmergente("No se actualizó correctamente el producto.");
        }

    }

    @FXML
    private void eventBtnEliminar(ActionEvent event) {
        Producto productoSeleccionado = tblProductos.getSelectionModel().getSelectedItem();
        ProductoDAO productoDAO = new ProductoDAO();
        if (productoDAO.eliminar(productoSeleccionado.getClave())) {
            lblCabeceraProd.setText("Artículo: #          Categoría: ");
            txtNombre.setText("");
            txtNombre.editableProperty().set(false);
            txtStock.setText("");
            txtStock.editableProperty().set(false);
            txtPrecioCompra.setText("");
            txtPrecioCompra.editableProperty().set(false);
            txtPrecioVenta.setText("");
            txtPrecioVenta.editableProperty().set(false);
            txtCantMin.setText("");
            txtCantMin.editableProperty().set(false);
            txtCantMax.setText("");
            txtCantMax.editableProperty().set(false);
            lblUnidad.setText("Unidad: ");
            lblCodigo.setText("Código: ");
            Image image = new Image("/images/image_placeholder.png");
            imgProducto.setImage(image);
            lblVentasTotales.setText("Ventas totales en últimos dos años: ");
            lblComprasTotales.setText("Compras totales en últimos dos años: ");
            lblProveedor.setText("Proveedor: ");
            cargaTabla();
            btnActualizar.setDisable(true);
            btnEliminar.setDisable(true);
            VentanaEmergenteUtils.mostrarVentanaEmergente("El producto fué eliminado correctamente.");
        } else {
            VentanaEmergenteUtils.mostrarVentanaEmergente("No se eliminó correctamente el producto.");
        }

    }

    @FXML
    private void eventBtnCerrarSesion(ActionEvent event) throws IOException {
        UserSession.clear();
        App.setRoot("InicioSesion");
    }

}
