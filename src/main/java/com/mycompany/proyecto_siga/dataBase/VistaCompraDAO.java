/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_siga.dataBase;

import com.mycompany.proyecto_siga.objects.VistaCompra;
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
public class VistaCompraDAO implements DAO<VistaCompra>{

    @Override
    public VistaCompra obtenerPorId(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<VistaCompra> obtenerTodos() {
        List<VistaCompra> compras = new ArrayList<>();
        String query = "SELECT * FROM VISTA_COMPRAS";
        
        try(Connection connection = DataBaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(query); ResultSet resultSet = statement.executeQuery()){
            
            while (resultSet.next()){
                compras.add(new VistaCompra(
                        resultSet.getInt("Numero"),
                        resultSet.getString("Fecha_Com"),
                        resultSet.getString("Hor_Com"),
                        resultSet.getString("Nom_Prov"),
                        resultSet.getString("Tipo_Com"),
                        resultSet.getString("Producto"),
                        resultSet.getInt("Cant_Com"),
                        resultSet.getFloat("Costo")
                ));
            }
        } catch (SQLException e){
            System.err.println("Error, no se pudieron obtener los datos de la vista compras: " + e.getMessage());
        }
        return compras;
    }

    @Override
    public boolean insertar(VistaCompra t) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean actualizar(VistaCompra t) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean eliminar(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
