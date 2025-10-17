/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_siga.dataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author salut
 */
public class DataBaseConnection {
    private static final String URL = "jdbc:sqlserver://localhost:61315;databaseName=SIGA_DATABASE;encrypt=false";
    private static final String USUARIO = "UsuarioConexion";
    private static final String CONTRA = "ContraUC_BD";
    
    /**
     * Método para obtener una conexión a la base de datos.
     *
     * @return Objeto Connection
     * @throws SQLException Si ocurre un error al conectar
     */
    public static Connection getConnection() throws SQLException{
        try{
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException e){
            System.err.println("Error al cargar el driver de SQL Server: " + e.getMessage());
        }
        return DriverManager.getConnection(URL, USUARIO, CONTRA);
    }
    
    /**
     * Método para cerrar una conexión.
     *
     * @param connection La conexión a cerrar
     */
    public static void cerrarConexion(Connection connection){
        if(connection != null){
            try{
                connection.close();
            } catch (SQLException e){
                System.err.println("Error al cerrar la conexion: " + e.getMessage());
            }
        }
    }
}