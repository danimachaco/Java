package com.example.elrastro.repository;

import com.example.elrastro.model.Producto;
import com.example.elrastro.model.Venta;
import com.example.elrastro.model.VentaCabecera;
import org.springframework.stereotype.Repository;

import java.io.*;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Repository
public class VentaDAO {

    private String URL = "jdbc:mysql://localhost:3306/elrastro";
    private String user = "root";
    private String password = "1234";

    public int insertarVenta(int idVenta, Producto producto, int cantidad_prod) {

        int nR = producto.getNum_ref();
        double precio = producto.getPrecio();
        int stock = producto.getStock();
        double importe;
        int stockFinal;

        if(!(stock >= cantidad_prod)){
            System.out.println("Stock insuficiente");
            return stock;
        }

        importe = precio*cantidad_prod;
        stockFinal = stock - cantidad_prod;


        String sql = "INSERT INTO ventas (idVenta, numRef_prod, cantidad_prod, importe) VALUES (?, ?, ?, ?)";

        try(Connection conn = DriverManager.getConnection(URL, user,password);
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1, idVenta);
            ps.setInt(2, nR);
            ps.setInt(3, cantidad_prod);
            ps.setDouble(4, importe);

            ps.executeUpdate();

        }catch(SQLException e){
            e.printStackTrace();
        }

        return stockFinal;
    }

    public int crearCabecera(){
        int id = 0;

        String sql = "INSERT INTO ventas_cabecera (idVenta) VALUES (0)";

        try (Connection conn = DriverManager.getConnection(URL, user, password);
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                id = rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return id;
    }

    public double calcularTotal(int idVenta) {
        double total = 0;

        String sql = "SELECT SUM(importe) AS total FROM ventas WHERE idVenta = ?";

        try (Connection conn = DriverManager.getConnection(URL, user, password);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idVenta);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                total = rs.getDouble("total");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return total;
    }

    public void actualizarTotal(int idVenta, double total) {
        String sql = "UPDATE ventas_cabecera SET total = ? WHERE idVenta = ?";

        try (Connection conn = DriverManager.getConnection(URL, user, password);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, total);
            ps.setInt(2, idVenta);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<VentaCabecera> listarVentasCabecera() {
        List<VentaCabecera> lista = new ArrayList<>();

        String sql = "SELECT idVenta, fecha, total FROM ventas_cabecera ORDER BY idVenta DESC";

        try (Connection conn = DriverManager.getConnection(URL, user, password);
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                VentaCabecera v = new VentaCabecera();
                v.setIdVenta(rs.getInt("idVenta"));
                Timestamp ts = rs.getTimestamp("fecha");
                LocalDateTime fecha = ts.toLocalDateTime();
                v.setFecha(fecha);
                v.setTotal(rs.getDouble("total"));
                lista.add(v);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    public List<Venta> listarVentasPorId(int idVenta) {
        List<Venta> lista = new ArrayList<>();

        String sql = "SELECT * FROM ventas WHERE idVenta = ?";

        try (Connection conn = DriverManager.getConnection(URL, user, password);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idVenta);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Venta v = new Venta();
                v.setIdVenta(rs.getInt("idVenta"));
                v.setNumRef_prod(rs.getInt("numRef_prod"));
                v.setCantidad_prod(rs.getInt("cantidad_prod"));
                v.setImporte(rs.getDouble("importe"));
                lista.add(v);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }


}
