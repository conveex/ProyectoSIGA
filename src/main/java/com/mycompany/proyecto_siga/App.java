package com.mycompany.proyecto_siga;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import javafx.scene.image.Image;
import javafx.stage.Screen;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        Image logo = new Image(App.class.getResourceAsStream("/images/logo.png"));
        Parent root = loadFXML("InicioSesion");
        scene = new Scene(root);
        stage.setScene(scene);
        stage.setWidth(root.prefWidth(-1) + 16);
        stage.setHeight(root.prefHeight(-1) + 30);
        centerStage(stage, root);
        stage.setTitle("SIGA - Inicio de sesión");
        stage.getIcons().add(logo);
        stage.show();
    }

    public static void setRoot(String fxml) throws IOException {
        Parent newRoot = loadFXML(fxml);
        
        scene.setRoot(newRoot);
        
        Stage stage = (Stage) scene.getWindow();
        
        switch(fxml){
            case "InicioSesion":
                stage.setTitle("SIGA - Inicio de sesión");
                break;
            case "AgregarProducto":
                stage.setTitle("SIGA - Agregar producto");
                break;
            case "ConsultaCompras":
                stage.setTitle("SIGA - Consulta de compras");
                break;
            case "ConsultaProductosAdmin":
                stage.setTitle("SIGA - Consulta de productos (Administrador)");
                break;
            case "ConsultaProductosEmp":
                stage.setTitle("SIGA - Consulta de productos (Empleado)");
                break;
            case "ConsultaVentas":
                stage.setTitle("SIGA - Consulta de ventas");
                break;
            case "RegistroVenta":
                stage.setTitle("SIGA - Registro de venta");
                break;
            case "AlertaStock":
                stage.setTitle("SIGA - Alerta de stock");
                break;
        }
        
        stage.setWidth(newRoot.prefWidth(-1) + 16);
        stage.setHeight(newRoot.prefHeight(-1) + 30);
        
        centerStage(stage, newRoot);
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

    private static void centerStage(Stage stage, Parent root) {
        double screenWidth = Screen.getPrimary().getVisualBounds().getWidth();
        double screenHeight = Screen.getPrimary().getVisualBounds().getHeight();
        double windowWidth = root.prefWidth(-1) + 16;
        double windowHeight = root.prefHeight(-1) + 30;
        double x = (screenWidth - windowWidth) / 2;
        double y = (screenHeight - windowHeight) / 2;
        stage.setX(x);
        stage.setY(y);
    }   

}