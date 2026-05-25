package ej_03;

public class Pedido {

    private int id;
    private int id_producto;
    private String fecha;
    private int cantidad;

    public Pedido(int id, int idProducto, String fecha, int cantidad) {
        this.id = id;
        this.id_producto = idProducto;
        this.cantidad = cantidad;
        this.fecha = fecha;
    }

    public Pedido() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId_producto() {
        return id_producto;
    }

    public void setId_producto(int id_producto) {
        this.id_producto = id_producto;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }


    @Override
    public String toString() {
        return "{" +
                "id=" + id +
                ", id_producto='" + id_producto + '\'' +
                ", fecha='" + fecha + '\'' +
                ", cantidad=" + cantidad +
                '}';
    }
}
