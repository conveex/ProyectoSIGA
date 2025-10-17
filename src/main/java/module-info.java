module com.mycompany.proyecto_siga {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;
    requires java.sql;

    opens com.mycompany.proyecto_siga to javafx.fxml;
    opens com.mycompany.proyecto_siga.controllers to javafx.fxml;
    exports com.mycompany.proyecto_siga;
    exports com.mycompany.proyecto_siga.controllers;
}
