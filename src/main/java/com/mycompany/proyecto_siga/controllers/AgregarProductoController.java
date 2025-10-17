/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.proyecto_siga.controllers;

import com.mycompany.proyecto_siga.App;
import com.mycompany.proyecto_siga.dataBase.CompraDAO;
import com.mycompany.proyecto_siga.dataBase.ProductoDAO;
import com.mycompany.proyecto_siga.dataBase.ProveedorDAO;
import com.mycompany.proyecto_siga.objects.Compra;
import com.mycompany.proyecto_siga.objects.Producto;
import com.mycompany.proyecto_siga.objects.Proveedor;
import com.mycompany.proyecto_siga.session.UserSession;
import com.mycompany.proyecto_siga.utils.FormatosTexto;
import com.mycompany.proyecto_siga.utils.VentanaEmergenteUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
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
import javafx.scene.control.ListCell;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.stage.FileChooser;
import javafx.stage.Window;

/**
 * FXML Controller class
 *
 * @author salut
 */
public class AgregarProductoController implements Initializable {

    @FXML
    private Button btnVerProductos;
    @FXML
    private Button btnHacerVenta;
    @FXML
    private Button btnVerCompras;
    @FXML
    private Button btnVerVentas;
    @FXML
    private Label lblError;
    @FXML
    private Label lblNombre;
    @FXML
    private TextField txtNombreProd;
    @FXML
    private Label lblStock1;
    @FXML
    private ComboBox<String> cBoxCategoria;
    @FXML
    private Label lblStock;
    @FXML
    private TextField txtStock;
    @FXML
    private Label lblPrecioVenta1;
    @FXML
    private TextField txtPrecioCompra;
    @FXML
    private Label lblPrecioVenta;
    @FXML
    private TextField txtPrecioVenta;
    @FXML
    private Label lblCantMin;
    @FXML
    private TextField txtCantMin;
    @FXML
    private Label lblCantMax;
    @FXML
    private TextField txtCantMax;
    @FXML
    private Label lblCantMax2;
    @FXML
    private TextField txtUnidad;
    @FXML
    private ComboBox<String> cBoxUnidad;
    @FXML
    private Label lblStock2;
    @FXML
    private TextField txtCodigo;
    @FXML
    private Button btnImagen;
    @FXML
    private ImageView imageProducto;
    @FXML
    private Label lblCantMax16;
    @FXML
    private ComboBox<Proveedor> cBoxProveedor;
    @FXML
    private Label lblCantMax1;
    @FXML
    private TextField txtNombreProv;
    @FXML
    private Label lblCantMax11;
    @FXML
    private TextField txtCorreo;
    @FXML
    private Label lblCantMax12;
    @FXML
    private TextField txtTelefono;
    @FXML
    private Label lblCantMax13;
    @FXML
    private TextField txtRFC;
    @FXML
    private Label lblCantMax14;
    @FXML
    private TextField txtEmpresa;
    @FXML
    private Label lblCantMax15;
    @FXML
    private ComboBox<String> cBoxTransaccion;
    @FXML
    private Button btnAnadir;
    byte[] newImageBytes;
    boolean esOtro;
    Image defaultImage = new Image("/images/mas_simbolo.png");

    /**
     * Initializes the controller class.
     *
     * @param url
     * @param rb
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        ProveedorDAO proveedorDAO = new ProveedorDAO();
        ObservableList<String> categorias = FXCollections.observableArrayList(
                "Revistas y Publicaciones",
                "Alimentos y Bebidas",
                "Artículos de Papelería",
                "Salud y Bienestar"
        );
        ObservableList<String> transacciones = FXCollections.observableArrayList(
                "Efectivo",
                "Tarjeta",
                "Transferencia",
                "Otro"
        );
        ObservableList<String> unidades = FXCollections.observableArrayList(
                "Unidades",
                "Paquetes",
                "Gramos",
                "Litros",
                "Mililitros",
                "Kilogramos"
        );
        List<Proveedor> listaProveedores = proveedorDAO.obtenerTodos();
        ObservableList<Proveedor> proveedores = FXCollections.observableArrayList();
        for (Proveedor proveedor : listaProveedores) {
            proveedores.add(proveedor);
        }
        proveedores.add(new Proveedor("Otro...", "", "", "", ""));
        cBoxProveedor.setItems(proveedores);
        cBoxProveedor.setCellFactory(param -> new ListCell<Proveedor>() {
            @Override
            protected void updateItem(Proveedor item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(item.getNombre());
                }
            }
        });
        cBoxProveedor.setButtonCell(cBoxProveedor.getCellFactory().call(null));
        cBoxCategoria.setItems(categorias);
        cBoxUnidad.setItems(unidades);
        cBoxTransaccion.setItems(transacciones);

        FormatosTexto.limitarCaracteres(txtNombreProd, 63);
        FormatosTexto.configAlfabeto(txtNombreProd);
        FormatosTexto.limitarCaracteres(txtStock, 5);
        FormatosTexto.configSoloNumeros(txtStock);
        FormatosTexto.limitarCaracteres(txtPrecioCompra, 8);
        FormatosTexto.configNumerosFlotantes(txtPrecioCompra);
        FormatosTexto.limitarCaracteres(txtPrecioVenta, 8);
        FormatosTexto.configNumerosFlotantes(txtPrecioVenta);
        FormatosTexto.limitarCaracteres(txtCantMin, 5);
        FormatosTexto.configSoloNumeros(txtCantMin);
        FormatosTexto.limitarCaracteres(txtCantMax, 5);
        FormatosTexto.configSoloNumeros(txtCantMax);
        FormatosTexto.limitarCaracteres(txtUnidad, 3);
        FormatosTexto.configSoloNumeros(txtUnidad);
        FormatosTexto.limitarCaracteres(txtCodigo, 10);
        FormatosTexto.configSoloNumeros(txtCodigo);
        FormatosTexto.limitarCaracteres(txtNombreProv, 34);
        FormatosTexto.configAlfabeto(txtNombreProv);
        FormatosTexto.limitarCaracteres(txtCorreo, 63);
        FormatosTexto.limitarCaracteres(txtTelefono, 12);
        FormatosTexto.configSoloNumeros(txtTelefono);
        FormatosTexto.limitarCaracteres(txtRFC, 13);
        FormatosTexto.configAlfabeto(txtRFC);
        FormatosTexto.limitarCaracteres(txtEmpresa, 63);
        FormatosTexto.configAlfabeto(txtEmpresa);

    }

    @FXML
    private void eventBtnVerProductos(ActionEvent event) throws IOException {
        App.setRoot("ConsultaProductosAdmin");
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
    private void eventTypeNombreProd(KeyEvent event) {
    }

    @FXML
    private void eventShowBoxCategoria(Event event) {
    }

    @FXML
    private void eventClickBoxCategoria(MouseEvent event) {
    }

    @FXML
    private void eventBoxCategoria(ActionEvent event) {
    }

    @FXML
    private void eventTypeStock(KeyEvent event) {
    }

    @FXML
    private void eventTypePrecioCompra(KeyEvent event) {
    }

    @FXML
    private void eventTypePrecioVenta(KeyEvent event) {
    }

    @FXML
    private void eventTypeCantMin(KeyEvent event) {
    }

    @FXML
    private void eventTypeCantMax(KeyEvent event) {
    }

    @FXML
    private void eventShowBoxUnidad(Event event) {
    }

    @FXML
    private void eventClickBoxUnidad(MouseEvent event) {
    }

    @FXML
    private void eventBoxUnidad(ActionEvent event) {
        String unidadSeleccionada = cBoxUnidad.getValue();
        if (unidadSeleccionada != null) {
            if (unidadSeleccionada.equals("Unidades") || unidadSeleccionada.equals("Paquetes")) {
                txtUnidad.setDisable(true);
                txtUnidad.setText("");
            } else {
                txtUnidad.setDisable(false);
            }
        }
    }

    @FXML
    private void eventTypeCodigo(KeyEvent event) {
    }

    @FXML
    private void eventClickImage(MouseEvent event) {
    }

    @FXML
    private void eventBtnImagen(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Image files", "*.png", "*.jpg", "*.jpeg", "*.gif"));
        File file = fileChooser.showOpenDialog((Window) btnImagen.getScene().getWindow());
        if (file != null) {
            try {
                FileInputStream fis = new FileInputStream(file);
                byte[] imageBytes = new byte[(int) file.length()];
                fis.read(imageBytes);
                fis.close();

                Image image = new Image(file.toURI().toString());
                imageProducto.setImage(image);
                newImageBytes = imageBytes;

            } catch (FileNotFoundException ex) {
                System.err.println("Error en la carga, imagen no encontrada: " + ex.getMessage());
            } catch (IOException ex) {
                System.err.println("Error en la carga de la imagen: " + ex.getMessage());
            }
        }
    }

    @FXML
    private void eventShowBoxProv(Event event) {
    }

    @FXML
    private void eventClickBoxProv(MouseEvent event) {
    }

    @FXML
    private void eventBoxProveedor(ActionEvent event) {
        Proveedor proveedorSeleccionado = cBoxProveedor.getValue();
        if (proveedorSeleccionado != null) {
            if (proveedorSeleccionado.getNombre().equals("Otro...")) {
                txtNombreProv.setDisable(false);
                txtNombreProv.setText("");
                txtCorreo.setDisable(false);
                txtCorreo.setText("");
                txtTelefono.setDisable(false);
                txtTelefono.setText("");
                txtRFC.setDisable(false);
                txtRFC.setText("");
                txtEmpresa.setDisable(false);
                txtEmpresa.setText("");
                cBoxTransaccion.setDisable(false);
                esOtro = true;
            } else {
                txtNombreProv.setDisable(true);
                txtNombreProv.setText(proveedorSeleccionado.getNombre());
                txtCorreo.setDisable(true);
                txtCorreo.setText(proveedorSeleccionado.getCorreo());
                txtTelefono.setDisable(true);
                txtTelefono.setText(proveedorSeleccionado.getTelefono());
                txtRFC.setDisable(true);
                txtRFC.setText(proveedorSeleccionado.getRFC());
                txtEmpresa.setDisable(true);
                txtEmpresa.setText(proveedorSeleccionado.getEmpresa());
                cBoxTransaccion.setDisable(false);
                esOtro = false;
            }
        }
    }

    @FXML
    private void eventTypeNombreProv(KeyEvent event) {
    }

    @FXML
    private void eventTypeCorreo(KeyEvent event) {
    }

    @FXML
    private void eventTypeTelefono(KeyEvent event) {
    }

    @FXML
    private void eventTypeRFC(KeyEvent event) {
    }

    @FXML
    private void eventTypeEmpresa(KeyEvent event) {
    }

    @FXML
    private void eventClickTransaccion(MouseEvent event) {
    }

    @FXML
    private void eventBoxTransaccion(ActionEvent event) {
    }

    private boolean esCampoInvalido(String campo) {
        return campo == null || campo.trim().isEmpty();
    }

    @FXML
    private void eventBtnAnadir(ActionEvent event) {

        if (esCampoInvalido(txtNombreProd.getText()) || esCampoInvalido(txtStock.getText())
                || esCampoInvalido(txtPrecioCompra.getText()) || esCampoInvalido(txtPrecioVenta.getText())
                || esCampoInvalido(txtCantMin.getText()) || esCampoInvalido(txtCantMax.getText())
                || esCampoInvalido(txtCodigo.getText())
                || esCampoInvalido(txtNombreProv.getText()) || esCampoInvalido(txtCorreo.getText())
                || esCampoInvalido(txtTelefono.getText()) || esCampoInvalido(txtRFC.getText())
                || esCampoInvalido(txtEmpresa.getText()) || cBoxCategoria.getValue() == null
                || cBoxUnidad.getValue() == null || cBoxProveedor.getValue() == null || cBoxTransaccion.getValue() == null) {
            VentanaEmergenteUtils.mostrarVentanaEmergente("Por favor, llena todos los campos correctamente.");
            return;
        }

        if (!cBoxUnidad.getValue().equals("Unidades") && !cBoxUnidad.getValue().equals("Paquetes") && esCampoInvalido(txtUnidad.getText())) {
            VentanaEmergenteUtils.mostrarVentanaEmergente("Por favor, llena todos los campos correctamente.");
            return;
        }

        if (imageProducto.getImage().getUrl().equals(defaultImage.getUrl())) {
            VentanaEmergenteUtils.mostrarVentanaEmergente("Por favor, selecciona una imagen diferente a la predeterminada.");
            return;
        }

        if (Integer.parseInt(txtStock.getText()) == 0 || Integer.parseInt(txtCodigo.getText()) == 0) {
            VentanaEmergenteUtils.mostrarVentanaEmergente("El código y el stock inicial deben de ser diferentes de cero.");
            return;
        }

        if (Integer.parseInt(txtStock.getText()) < Integer.parseInt(txtCantMin.getText())) {
            VentanaEmergenteUtils.mostrarVentanaEmergente("El stock incial no puede ser menor a la cantidad mínima de alerta.");
            return;
        }

        if (Integer.parseInt(txtStock.getText()) > Integer.parseInt(txtCantMax.getText())) {
            VentanaEmergenteUtils.mostrarVentanaEmergente("El stock incial no puede ser mayor a la cantidad máxima de alerta.");
            return;
        }

        if (Float.parseFloat(txtPrecioCompra.getText()) <= 0 || Float.parseFloat(txtPrecioVenta.getText()) <= 0
                || Integer.parseInt(txtCantMin.getText()) <= 0 || Integer.parseInt(txtCantMax.getText()) <= 0) {
            VentanaEmergenteUtils.mostrarVentanaEmergente("Los precios y cantidades de alerta deben de ser mayores a cero.");
            return;
        }

        if (Float.parseFloat(txtPrecioCompra.getText()) - Float.parseFloat(txtPrecioVenta.getText()) > -1) {
            VentanaEmergenteUtils.mostrarVentanaEmergente("La ganancia de venta de producto debe de ser mayor a $1.00.");
            return;
        }

        if (Integer.parseInt(txtCantMin.getText()) - Integer.parseInt(txtCantMax.getText()) > -10) {
            VentanaEmergenteUtils.mostrarVentanaEmergente("La cantidad minima de alerta debe de ser menor por minimo 10 unidades a la maxima.");
            return;
        }

        if (!txtCorreo.getText().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            VentanaEmergenteUtils.mostrarVentanaEmergente("El correo electrónico debe tener un formato válido (ej. usuario@dominio.com).");
            return;
        }

        if (txtTelefono.getText().length() != 12) {
            VentanaEmergenteUtils.mostrarVentanaEmergente("El teléfono debe contener exactamente 12 caracteres numéricos.");
            return;
        }

        ProductoDAO productoDAO = new ProductoDAO();
        ProveedorDAO proveedorDAO = new ProveedorDAO();
        CompraDAO compraDAO = new CompraDAO();

        if (productoDAO.obtenerPorId(Integer.parseInt(txtCodigo.getText())) != null) {
            /*
                NOTA IMPORTANTE:
                ESTO TIENE EN CUENTA A LOS PRODUCTOS
                "ELIMINADOS" PREVIAMENTE ENTONCES NO
                TE PERMITIRA AGREGAR PRODUCTOS QUE YA
                HAN ESTADO HISTORICAMENTE, MODIFICAR DESPUES
             */
            VentanaEmergenteUtils.mostrarVentanaEmergente("No puedes agregar un producto existente en el inventario");
            return;
        }

        String unidadSeleccionada = cBoxUnidad.getValue();
        String cantidadUnidadSeleccionada = txtUnidad.getText();
        String cantidadUnidad = "";

        if (!unidadSeleccionada.equals("Unidades") && !unidadSeleccionada.equals("Paquetes")) {
            cantidadUnidad = cantidadUnidadSeleccionada + " " + obtenerAbreviaturaUnidad(unidadSeleccionada);
        } else {
            cantidadUnidad = obtenerAbreviaturaUnidad(unidadSeleccionada);
        }

        ZoneId zonaCiudadMexico = ZoneId.of("America/Mexico_City");

        ZonedDateTime ahora = ZonedDateTime.now(zonaCiudadMexico);

        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yy");
        String fechaFormateada = ahora.format(formatoFecha);

        DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm");
        String horaFormateada = ahora.format(formatoHora);

        Producto producto = new Producto(
                Integer.parseInt(txtCodigo.getText()),
                txtNombreProd.getText(),
                cBoxCategoria.getValue(),
                Integer.parseInt(txtCantMin.getText()),
                Integer.parseInt(txtCantMax.getText()),
                Integer.parseInt(txtStock.getText()),
                Float.parseFloat(txtPrecioCompra.getText()),
                Float.parseFloat(txtPrecioVenta.getText()),
                newImageBytes,
                cantidadUnidad,
                true
        );
        Proveedor proveedor;
        if (esOtro) {
            proveedor = new Proveedor(
                    txtNombreProv.getText(),
                    txtRFC.getText(),
                    txtCorreo.getText(),
                    txtTelefono.getText(),
                    txtEmpresa.getText()
            );
            proveedorDAO.insertar(proveedor);
            int claveProveedor = proveedorDAO.obtenerClaveProveedor(proveedor);
            proveedor.setClave(claveProveedor);

        } else {
            proveedor = cBoxProveedor.getValue();
        }

        Compra compra = new Compra(
                fechaFormateada,
                horaFormateada,
                cBoxTransaccion.getValue(),
                Integer.parseInt(txtStock.getText()),
                UserSession.getUsuarioActivo().getClave(),
                proveedor.getClave(),
                Integer.parseInt(txtCodigo.getText())
        );

        productoDAO.insertar(producto);
        compraDAO.insertar(compra);

        txtNombreProv.setDisable(true);
        txtNombreProv.setText("");
        txtCorreo.setDisable(true);
        txtCorreo.setText("");
        txtTelefono.setDisable(true);
        txtTelefono.setText("");
        txtRFC.setDisable(true);
        txtRFC.setText("");
        txtEmpresa.setDisable(true);
        txtEmpresa.setText("");
        cBoxTransaccion.setDisable(true);
        cBoxTransaccion.setValue(null);
        cBoxProveedor.setValue(null);
        txtNombreProd.setText("");
        cBoxCategoria.setValue(null);
        txtStock.setText("");
        txtPrecioCompra.setText("");
        txtPrecioVenta.setText("");
        txtCantMin.setText("");
        txtCantMax.setText("");
        txtUnidad.setText("");
        txtUnidad.setDisable(true);
        cBoxUnidad.setValue(null);
        txtCodigo.setText("");
        imageProducto.setImage(defaultImage);

        VentanaEmergenteUtils.mostrarVentanaEmergente("Producto añadido con éxito");

    }

    private String obtenerAbreviaturaUnidad(String unidad) {
        switch (unidad) {
            case "Gramos":
                return "g";
            case "Litros":
                return "l";
            case "Mililitros":
                return "ml";
            case "Kilogramos":
                return "kg";
            case "Unidades":
                return "Unidades";
            case "Paquetes":
                return "Paquetes";
            default:
                return "";
        }
    }

}
