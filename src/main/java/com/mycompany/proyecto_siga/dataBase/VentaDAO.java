/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_siga.dataBase;

import com.mycompany.proyecto_siga.objects.Venta;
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
public class VentaDAO implements DAO<Venta> {

    private static final String TABLA = "TABLA_VENTA";

    @Override
    public Venta obtenerPorId(int id) {
        String query = "SELECT * FROM " + TABLA + " WHERE Clv_Ven=?";
        Venta venta = null;
        try (Connection connection = DataBaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    venta = new Venta(
                            resultSet.getInt("Clv_Ven"),
                            resultSet.getString("Fecha_Ven"),
                            resultSet.getString("Hor_Ven"),
                            resultSet.getString("Tipo_Ven"),
                            resultSet.getInt("Cant_Ven"),
                            resultSet.getInt("Clv_Us1"),
                            resultSet.getInt("Clv_Prod1")
                    );
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener una venta especifica: " + e.getMessage());
        }
        return venta;
    }

    @Override
    public List<Venta> obtenerTodos() {
        String query = "SELECT * FROM " + TABLA;
        List<Venta> ventas = new ArrayList<>();

        try (Connection connection = DataBaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(query); ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                ventas.add(new Venta(
                        resultSet.getInt("Clv_Ven"),
                        resultSet.getString("Fecha_Ven"),
                        resultSet.getString("Hor_Ven"),
                        resultSet.getString("Tipo_Ven"),
                        resultSet.getInt("Cant_Ven"),
                        resultSet.getInt("Clv_Us1"),
                        resultSet.getInt("Clv_Prod1")
                ));
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener todas las ventas: " + e.getMessage());
        }
        return ventas;
    }

    @Override
    public boolean insertar(Venta t) {
        String query = "INSERT INTO " + TABLA + " VALUES(?, ?, ?, ?, ?, ?)";

        try (Connection connection = DataBaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setString(1, t.getFecha());
            statement.setString(2, t.getHora());
            statement.setString(3, t.getTipo());
            statement.setInt(4, t.getCantidad());
            statement.setInt(5, t.getClaveUsuario());
            statement.setInt(6, t.getClaveProducto());

            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error al insertar una venta nueva: " + e.getMessage());
        }
        return false;
    }

    @Override
    public boolean actualizar(Venta t) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean eliminar(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
