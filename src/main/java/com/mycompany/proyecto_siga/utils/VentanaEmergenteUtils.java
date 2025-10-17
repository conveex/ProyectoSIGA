/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_siga.utils;

/**
 *
 * @author salut
 */
import com.mycompany.proyecto_siga.controllers.VentanaEmergenteController;
import com.mycompany.proyecto_siga.controllers.AlertaStockController;
import com.mycompany.proyecto_siga.objects.Producto;
import com.mycompany.proyecto_siga.objects.Proveedor;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class VentanaEmergenteUtils {

    /**
     * Abre una ventana emergente con el texto proporcionado.
     *
     * @param texto El texto a mostrar en la ventana.
     */
    public static void mostrarVentanaEmergente(String texto) {
        try {
            FXMLLoader loader = new FXMLLoader(VentanaEmergenteUtils.class.getResource("/com/mycompany/proyecto_siga/VentanaEmergente.fxml"));
            Parent root = loader.load();

            VentanaEmergenteController controller = loader.getController();
            controller.setTextoPrincipal(texto);

            Stage ventanaEmergente = new Stage();
            ventanaEmergente.setTitle("SIGA - Mensaje Importante");
            ventanaEmergente.setScene(new Scene(root, 408, 226));
            ventanaEmergente.initModality(Modality.APPLICATION_MODAL); // Bloquea la interacción con la ventana principal
            ventanaEmergente.setResizable(false);
            ventanaEmergente.getIcons().add(new Image(VentanaEmergenteUtils.class.getResourceAsStream("/images/logo.png")));
            ventanaEmergente.showAndWait();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void mostrarAlertaStock(Producto producto, Proveedor proveedor, boolean esBajo){
        try {
            FXMLLoader loader = new FXMLLoader(VentanaEmergenteUtils.class.getResource("/com/mycompany/proyecto_siga/AlertaStock.fxml"));
            Parent root = loader.load();
            
            AlertaStockController controller = loader.getController();
            controller.setTexto(producto, proveedor, esBajo);
            
            Stage alertaStock = new Stage();
            alertaStock.setTitle("SIGA - ALERTA");
            alertaStock.setScene(new Scene(root, 430, 331));
            alertaStock.initModality(Modality.APPLICATION_MODAL);
            alertaStock.setResizable(false);
            alertaStock.getIcons().add(new Image(VentanaEmergenteUtils.class.getResourceAsStream("/images/logo.png")));
            alertaStock.showAndWait();
        } catch (Exception e){
            e.printStackTrace();
        }
    }
}

