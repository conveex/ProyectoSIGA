/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_siga.objects;

/**
 *
 * @author salut
 */
public class Venta {
    private int clave;
    private String fecha;
    private String hora;
    private String tipo;
    private int cantidad;
    private int claveUsuario;
    private int claveProducto;

    public Venta(int clave, String fecha, String hora, String tipo, int cantidad, int claveUsuario, int claveProducto) {
        this.clave = clave;
        this.fecha = fecha;
        this.hora = hora;
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.claveUsuario = claveUsuario;
        this.claveProducto = claveProducto;
    }

    public Venta(String fecha, String hora, String tipo, int cantidad, int claveUsuario, int claveProducto) {
        this.fecha = fecha;
        this.hora = hora;
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.claveUsuario = claveUsuario;
        this.claveProducto = claveProducto;
    }
    
    public int getClave() {
        return clave;
    }

    public String getFecha() {
        return fecha;
    }

    public String getHora() {
        return hora;
    }

    public String getTipo() {
        return tipo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getClaveUsuario() {
        return claveUsuario;
    }

    public int getClaveProducto() {
        return claveProducto;
    }

    public void setClave(int clave) {
        this.clave = clave;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setClaveUsuario(int claveUsuario) {
        this.claveUsuario = claveUsuario;
    }

    public void setClaveProducto(int claveProducto) {
        this.claveProducto = claveProducto;
    }
    
}
