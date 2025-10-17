/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_siga.dataBase;

import com.mycompany.proyecto_siga.objects.Compra;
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
public class CompraDAO implements DAO<Compra> {

    private static final String TABLA = "TABLA_COMPRA";

    public Proveedor obtenerProveedorCompraDesdeProducto(int id){
        String query = "SELECT TOP 1 Clv_Prov, Nom_Prov, RFC_Prov, Cor_Prov, Tel_Prov, Empresa_Prov FROM TABLA_PROVEEDOR, TABLA_COMPRA WHERE Clv_Prov=Clv_Prov1 AND Clv_Prod2=?";
        Proveedor proveedor = null;
        try (Connection connection = DataBaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, id);
            try(ResultSet resultSet = statement.executeQuery()){
                if(resultSet.next()){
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
        } catch (SQLException e){
            System.err.println("Error al obtener el proveedor relacionado a la compra y producto: " + e.getMessage());
        }
        return proveedor;
    }
    
    public Compra obtenerPorIdProducto(int id){
        String query = "SELECT TOP 1 Clv_Com, Fecha_Com, Hor_Com, Tipo_Com, Cant_Com, Clv_Us2, Clv_Prov1, Clv_Prod2 FROM TABLA_COMPRA, TABLA_PRODUCTO WHERE Clv_Prod2=?";
        Compra compra = null;
        try (Connection connection = DataBaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    compra = new Compra(
                            resultSet.getInt("Clv_Com"),
                            resultSet.getString("Fecha_Com"),
                            resultSet.getString("Hor_Com"),
                            resultSet.getString("Tipo_Com"),
                            resultSet.getInt("Cant_Com"),
                            resultSet.getInt("Clv_Us2"),
                            resultSet.getInt("Clv_Prov1"),
                            resultSet.getInt("Clv_Prod2")
                    );
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener una compra especifica desde el producto: " + e.getMessage());
        }
        return compra;
    }
    
    @Override
    public Compra obtenerPorId(int id) {
        String query = "SELECT * FROM " + TABLA + " WHERE Clv_Com=?";
        Compra compra = null;
        try (Connection connection = DataBaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    compra = new Compra(
                            resultSet.getInt("Clv_Com"),
                            resultSet.getString("Fecha_Com"),
                            resultSet.getString("Hor_Com"),
                            resultSet.getString("Tipo_Com"),
                            resultSet.getInt("Cant_Com"),
                            resultSet.getInt("Clv_Us2"),
                            resultSet.getInt("Clv_Prov1"),
                            resultSet.getInt("Clv_Prod2")
                    );
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener una compra especifica: " + e.getMessage());
        }
        return compra;
    }

    @Override
    public List<Compra> obtenerTodos() {
        String query = "SELECT * FROM " + TABLA;
        List<Compra> compras = new ArrayList<>();

        try (Connection connection = DataBaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(query); ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                compras.add(new Compra(
                        resultSet.getInt("Clv_Com"),
                        resultSet.getString("Fecha_Com"),
                        resultSet.getString("Hor_Com"),
                        resultSet.getString("Tipo_Com"),
                        resultSet.getInt("Cant_Com"),
                        resultSet.getInt("Clv_Us2"),
                        resultSet.getInt("Clv_Prov1"),
                        resultSet.getInt("Clv_Prod2")
                ));
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener todas las compras: " + e.getMessage());
        }
        return compras;
    }

    @Override
    public boolean insertar(Compra t) {
        String query = "INSERT INTO " + TABLA + " VALUES(?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DataBaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setString(1, t.getFecha());
            statement.setString(2, t.getHora());
            statement.setString(3, t.getTipo());
            statement.setInt(4, t.getCantidad());
            statement.setInt(5, t.getClaveUsuario());
            statement.setInt(6, t.getClaveProveedor());
            statement.setInt(7, t.getClaveProducto());

            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error al insertar una compra nueva: " + e.getMessage());
        }
        return false;
    }

    @Override
    public boolean actualizar(Compra t) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean eliminar(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}