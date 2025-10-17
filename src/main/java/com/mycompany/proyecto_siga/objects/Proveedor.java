/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_siga.objects;

/**
 *
 * @author salut
 */
public class Proveedor {
    private int clave;
    private String nombre;
    private String RFC;
    private String correo;
    private String telefono;
    private String empresa;

    public Proveedor(int clave, String nombre, String RFC, String correo, String telefono, String empresa) {
        this.clave = clave;
        this.nombre = nombre;
        this.RFC = RFC;
        this.correo = correo;
        this.telefono = telefono;
        this.empresa = empresa;
    }
    
    public Proveedor(String nombre, String RFC, String correo, String telefono, String empresa){
        this.nombre = nombre;
        this.RFC = RFC;
        this.correo = correo;
        this.telefono = telefono;
        this.empresa = empresa;
    }

    public int getClave() {
        return clave;
    }

    public String getNombre() {
        return nombre;
    }

    public String getRFC() {
        return RFC;
    }

    public String getCorreo() {
        return correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setClave(int clave) {
        this.clave = clave;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setRFC(String RFC) {
        this.RFC = RFC;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }
    
}
