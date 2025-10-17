/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_siga.dataBase;

import com.mycompany.proyecto_siga.objects.Producto;
import com.mycompany.proyecto_siga.objects.Proveedor;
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
public class ProveedorDAO implements DAO<Proveedor>{
    
    private static final String TABLA = "TABLA_PROVEEDOR";

    public int obtenerClaveProveedor(Proveedor proveedor){
        int clave = -1;
        String query = "SELECT IDENT_CURRENT('TABLA_PROVEEDOR')";
        try (Connection connection = DataBaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(query)){
            ResultSet resultSet = statement.executeQuery();
            if(resultSet.next()){
                clave = resultSet.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener la id de proveedor: " + e.getMessage());
        }
        return clave;
    }
    
    @Override
    public Proveedor obtenerPorId(int id) {
        String query = "SELECT * FROM " + TABLA + " WHERE Clv_Prov=?";
        Proveedor proveedor = null;
        try (Connection connection = DataBaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    proveedor = new Proveedor(
                            resultSet.getInt("Clv_Prov"),
                            resultSet.getString("Nom_Prov"),
                            resultSet.getString("RFC_Prov"),
                            resultSet.getString("Cor_Prov"),
                            resultSet.getString("Tel_Prov"),
                            resultSet.getString("Empresa_Prov")
                    );
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener un proveedor especifico: " + e.getMessage());
        }
        return proveedor;
    }

    @Override
    public List<Proveedor> obtenerTodos() {
        String query = "SELECT * FROM " + TABLA;
        List<Proveedor> proveedores = new ArrayList<>();

        try (Connection connection = DataBaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(query); ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                proveedores.add(new Proveedor(
                        resultSet.getInt("Clv_Prov"),
                        resultSet.getString("Nom_Prov"),
                        resultSet.getString("RFC_Prov"),
                        resultSet.getString("Cor_Prov"),
                        resultSet.getString("Tel_Prov"),
                        resultSet.getString("Empresa_Prov")
                ));
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener todos los proveedores: " + e.getMessage());
        }
        return proveedores;
    }

    @Override
    public boolean insertar(Proveedor t) {
        String query = "INSERT INTO " + TABLA + " VALUES(?, ?, ?, ?, ?)";

        try (Connection connection = DataBaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setString(1, t.getNombre());
            statement.setString(2, t.getRFC());
            statement.setString(3, t.getCorreo());
            statement.setString(4, t.getTelefono());
            statement.setString(5, t.getEmpresa());

            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error al insertar un proveedor nuevo: " + e.getMessage());
        }
        return false;
    }

    @Override
    public boolean actualizar(Proveedor t) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean eliminar(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
