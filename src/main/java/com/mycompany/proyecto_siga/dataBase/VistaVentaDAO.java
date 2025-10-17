/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_siga.dataBase;

import com.mycompany.proyecto_siga.objects.VistaCompra;
import com.mycompany.proyecto_siga.objects.VistaVenta;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author salut
 */
public class VistaVentaDAO implements DAO<VistaVenta>{

    @Override
    public VistaVenta obtenerPorId(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<VistaVenta> obtenerTodos() {
        List<VistaVenta> ventas = new ArrayList<>();
        String query = "SELECT * FROM VISTA_VENTAS";
        
        try(Connection connection = DataBaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(query); ResultSet resultSet = statement.executeQuery()){
            
            while (resultSet.next()){
                ventas.add(new VistaVenta(
                        resultSet.getInt("Numero"),
                        resultSet.getString("Fecha_Ven"),
                        resultSet.getString("Hor_Ven"),
                        resultSet.getString("Nom_Us"),
                        resultSet.getString("Tipo_Ven"),
                        resultSet.getString("Producto"),
                        resultSet.getInt("Cant_Ven"),
                        resultSet.getFloat("Precio")
                ));
            }
        } catch (SQLException e){
            System.err.println("Error, no se pudieron obtener los datos de la vista ventas: " + e.getMessage());
        }
        return ventas;
    }

    @Override
    public boolean insertar(VistaVenta t) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean actualizar(VistaVenta t) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean eliminar(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
