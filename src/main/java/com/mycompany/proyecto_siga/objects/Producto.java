/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_siga.objects;

/**
 *
 * @author salut
 */
public class Producto {
    private int clave;
    private String nombre;
    private String categoria;
    private int cantidadMinimaAlerta;
    private int cantidadMaximaAlerta;
    private int stock;
    private float precioCompra;
    private float precioVenta;
    private byte[] imagen;
    private String unidad;
    private boolean estado;

    public Producto(int clave, String nombre, String categoria, int cantidadMinimaAlerta, int cantidadMaximaAlerta, int stock, float precioCompra, float precioVenta, byte[] imagen, String unidad, boolean estado) {
        this.clave = clave;
        this.nombre = nombre;
        this.categoria = categoria;
        this.cantidadMinimaAlerta = cantidadMinimaAlerta;
        this.cantidadMaximaAlerta = cantidadMaximaAlerta;
        this.stock = stock;
        this.precioCompra = precioCompra;
        this.precioVenta = precioVenta;
        this.imagen = imagen;
        this.unidad = unidad;
        this.estado = estado;
    }

    public int getClave() {
        return clave;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public int getCantidadMinimaAlerta() {
        return cantidadMinimaAlerta;
    }

    public int getCantidadMaximaAlerta() {
        return cantidadMaximaAlerta;
    }

    public int getStock() {
        return stock;
    }

    public float getPrecioCompra() {
        return precioCompra;
    }

    public float getPrecioVenta() {
        return precioVenta;
    }

    public byte[] getImagen() {
        return imagen;
    }

    public String getUnidad() {
        return unidad;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setClave(int clave) {
        this.clave = clave;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setCantidadMinimaAlerta(int cantidadMinimaAlerta) {
        this.cantidadMinimaAlerta = cantidadMinimaAlerta;
    }

    public void setCantidadMaximaAlerta(int cantidadMaximaAlerta) {
        this.cantidadMaximaAlerta = cantidadMaximaAlerta;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setPrecioCompra(float precioCompra) {
        this.precioCompra = precioCompra;
    }

    public void setPrecioVenta(float precioVenta) {
        this.precioVenta = precioVenta;
    }

    public void setImagen(byte[] imagen) {
        this.imagen = imagen;
    }

    public void setUnidad(String unidad) {
        this.unidad = unidad;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
    
}
