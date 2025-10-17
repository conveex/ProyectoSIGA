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
public class ProductoDAO implements DAO<Producto> {

    private static final String TABLA = "TABLA_PRODUCTO";

    public int obtenerComprasTotales(int id){
        String query = "SELECT COUNT(*) FROM TABLA_COMPRA WHERE Clv_Prod2 = ?";
        int cantidadCompras = 0;
        try (Connection connection = DataBaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, id);
            try(ResultSet resultSet = statement.executeQuery()){
                if(resultSet.next()){
                    cantidadCompras = resultSet.getInt(1);
                }
            }
        } catch (SQLException e){
            System.err.println("Error al obtener las compras totales: " + e.getMessage());
        }
        return cantidadCompras;
    }
    
    public int obtenerVentasTotales(int id){
        String query = "SELECT COUNT(*) FROM TABLA_VENTA WHERE Clv_Prod1 = ?";
        int cantidadVentas = 0;
        try (Connection connection = DataBaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, id);
            try(ResultSet resultSet = statement.executeQuery()){
                if(resultSet.next()){
                    cantidadVentas = resultSet.getInt(1);
                }
            }
        } catch (SQLException e){
            System.err.println("Error al obtener las ventas totales: " + e.getMessage());
        }
        return cantidadVentas;
    }
    
    public Proveedor obtenerProveedor(int id){
        String query = "SELECT * FROM TABLA_PROVEEDOR, TABLA_COMPRA, TABLA_PRODUCTO WHERE Clv_Prov = Clv_Prov1 AND Clv_Prod2 = ?";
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
            System.err.println("Error al obtener el proveedor del producto: " + e.getMessage());
        }
        return proveedor;
    }
    
    @Override
    public Producto obtenerPorId(int id) {
        String query = "SELECT * FROM " + TABLA + " WHERE Clv_Prod=?";
        Producto producto = null;
        try (Connection connection = DataBaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    producto = new Producto(
                            resultSet.getInt("Clv_Prod"),
                            resultSet.getString("Nom_Prod"),
                            resultSet.getString("Categoria"),
                            resultSet.getInt("CantMin_Prod"),
                            resultSet.getInt("CantMax_Prod"),
                            resultSet.getInt("Stock"),
                            resultSet.getFloat("Precio_Com"),
                            resultSet.getFloat("Precio_Ven"),
                            resultSet.getBytes("Img_Prod"),
                            resultSet.getString("Unidad"),
                            resultSet.getBoolean("Estado")
                    );
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener un producto especifico: " + e.getMessage());
        }
        return producto;
    }

    @Override
    public List<Producto> obtenerTodos() {
        String query = "SELECT * FROM " + TABLA;
        List<Producto> productos = new ArrayList<>();

        try (Connection connection = DataBaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(query); ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                productos.add(new Producto(
                        resultSet.getInt("Clv_Prod"),
                        resultSet.getString("Nom_Prod"),
                        resultSet.getString("Categoria"),
                        resultSet.getInt("CantMin_Prod"),
                        resultSet.getInt("CantMax_Prod"),
                        resultSet.getInt("Stock"),
                        resultSet.getFloat("Precio_Com"),
                        resultSet.getFloat("Precio_Ven"),
                        resultSet.getBytes("Img_Prod"),
                        resultSet.getString("Unidad"),
                        resultSet.getBoolean("Estado")
                ));
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener todos los productos: " + e.getMessage());
        }
        return productos;
    }

    @Override
    public boolean insertar(Producto t) {
        String query = "INSERT INTO " + TABLA + " VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DataBaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setInt(1, t.getClave());
            statement.setString(2, t.getNombre());
            statement.setString(3, t.getCategoria());
            statement.setInt(4, t.getCantidadMinimaAlerta());
            statement.setInt(5, t.getCantidadMaximaAlerta());
            statement.setInt(6, t.getStock());
            statement.setFloat(7, t.getPrecioCompra());
            statement.setFloat(8, t.getPrecioVenta());
            statement.setBytes(9, t.getImagen());
            statement.setString(10, t.getUnidad());
            statement.setBoolean(11, t.isEstado());

            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error al insertar un producto nuevo: " + e.getMessage());
        }
        return false;
    }

    @Override
    public boolean actualizar(Producto t) {
        String query = "UPDATE " + TABLA + " SET "
                + "Nom_Prod = ?, "
                + "Stock = ?, "
                + "Precio_Com = ?, "
                + "Precio_Ven = ?, "
                + "CantMin_Prod = ?, "
                + "CantMax_Prod = ? "
                + "WHERE Clv_Prod = ?";
        try (Connection connection = DataBaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setString(1, t.getNombre());
            statement.setInt(2, t.getStock());
            statement.setFloat(3, t.getPrecioCompra());
            statement.setFloat(4, t.getPrecioVenta());
            statement.setInt(5, t.getCantidadMinimaAlerta());
            statement.setInt(6, t.getCantidadMaximaAlerta());
            statement.setInt(7, t.getClave());

            int rowsAffected = statement.executeUpdate();

            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar un producto: " + e.getMessage());
        }
        return false;
    }

    @Override
    public boolean eliminar(int id) {
        String query = "UPDATE " + TABLA + " SET Estado = ? WHERE Clv_Prod = ?";
        try (Connection connection = DataBaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setBoolean(1, false); // Cambia el estado a inactivo
            statement.setInt(2, id);

            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error al eliminar el producto: " + e.getMessage());
        }
        return false;
    }

}
