/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.proyecto_siga.dataBase;

import java.util.List;

/**
 *
 * @author salut
 */
public interface DAO<T> {
    T obtenerPorId(int id);
    List<T> obtenerTodos();
    boolean insertar(T t);
    boolean actualizar(T t);
    boolean eliminar(int id);
}
