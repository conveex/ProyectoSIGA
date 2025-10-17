/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_siga.objects;

/**
 *
 * @author salut
 */
public class VistaCompra {
    private int numero;
    private String fecha;
    private String hora;
    private String proveedor;
    private String tipoCompra;
    private String producto;
    private int cantidad;
    private float costo;

    public VistaCompra(int numero, String fecha, String hora, String proveedor, String tipoCompra, String producto, int cantidad, float costo) {
        this.numero = numero;
        this.fecha = fecha;
        this.hora = hora;
        this.proveedor = proveedor;
        this.tipoCompra = tipoCompra;
        this.producto = producto;
        this.cantidad = cantidad;
        this.costo = costo;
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

    public String getProveedor() {
        return proveedor;
    }

    public String getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public float getCosto() {
        return costo;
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

    public void setProveedor(String proveedor) {
        this.proveedor = proveedor;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setCosto(float costo) {
        this.costo = costo;
    }

    public String getTipoCompra() {
        return tipoCompra;
    }

    public void setTipoCompra(String tipoCompra) {
        this.tipoCompra = tipoCompra;
    }
    
}
