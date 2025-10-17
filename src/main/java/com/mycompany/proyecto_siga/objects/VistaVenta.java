/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_siga.objects;

/**
 *
 * @author salut
 */
public class VistaVenta {
    private int numero;
    private String fecha;
    private String hora;
    private String usuario;
    private String tipoVenta;
    private String producto;
    private int cantidad;
    private float precio;

    public VistaVenta(int numero, String fecha, String hora, String usuario, String tipoVenta, String producto, int cantidad, float precio) {
        this.numero = numero;
        this.fecha = fecha;
        this.hora = hora;
        this.usuario = usuario;
        this.tipoVenta = tipoVenta;
        this.producto = producto;
        this.cantidad = cantidad;
        this.precio = precio;
    }

    public int getNumero() {
        return numero;
    }

    public String getFecha() {
        return fecha;
    }

    public String getHora() {
        return hora;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getTipoVenta() {
        return tipoVenta;
    }

    public String getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public float getPrecio() {
        return precio;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public void setTipoVenta(String tipoVenta) {
        this.tipoVenta = tipoVenta;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }
    
}
