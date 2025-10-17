/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_siga.objects;

/**
 *
 * @author salut
 */
public class Usuario {
    private int clave;
    private String nombre;
    private String contra;
    private boolean permisos;

    public Usuario(int clave, String nombre, String contra, boolean permisos) {
        this.clave = clave;
        this.nombre = nombre;
        this.contra = contra;
        this.permisos = permisos;
    }

    public int getClave() {
        return clave;
    }

    public String getNombre() {
        return nombre;
    }

    public String getContra() {
        return contra;
    }

    public boolean isPermisos() {
        return permisos;
    }

    public void setClave(int clave) {
        this.clave = clave;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setContra(String contra) {
        this.contra = contra;
    }

    public void setPermisos(boolean permisos) {
        this.permisos = permisos;
    }

    @Override
    public String toString() {
        return "Usuario{" + "clave=" + clave + ", nombre=" + nombre + ", contra=" + contra + ", permisos=" + permisos + '}';
    }
    
}
