package com.example.elrastro.model;

public class Venta {

    int idVenta;
    int numRef_prod;
    int cantidad_prod;
    double importe;

    public Venta() {
    }

    public Venta(int idVenta, int numRef_prod, int cantidad_prod, double importe) {
        this.idVenta = idVenta;
        this.numRef_prod = numRef_prod;
        this.cantidad_prod = cantidad_prod;
        this.importe = importe;
    }

    public int getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }

    public int getNumRef_prod() {
        return numRef_prod;
    }

    public void setNumRef_prod(int numRef_prod) {
        this.numRef_prod = numRef_prod;
    }

    public int getCantidad_prod() {
        return cantidad_prod;
    }

    public void setCantidad_prod(int cantidad_prod) {
        this.cantidad_prod = cantidad_prod;
    }

    public double getImporte() {
        return importe;
    }

    public void setImporte(double importe) {
        this.importe = importe;
    }

    @Override
    public String toString() {
        return "{" +
                "idVenta=" + idVenta +
                ", numRef_prod=" + numRef_prod +
                ", cantidad_prod=" + cantidad_prod +
                ", importe=" + importe +
                '}';
    }
}
