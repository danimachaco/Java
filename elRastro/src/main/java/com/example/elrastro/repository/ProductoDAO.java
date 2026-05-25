package com.example.elrastro.repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.example.elrastro.model.Producto;
import org.springframework.stereotype.Repository;

import java.io.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ProductoDAO {

    private String URL = "jdbc:mysql://localhost:3306/elrastro";
    private String user = "root";
    private String password = "1234";

    public ProductoDAO() {
        crearTablaSiNoExiste();
    }


    private void crearTablaSiNoExiste() {
        String sql = """
            CREATE TABLE IF NOT EXISTS productos (
                num_ref INTEGER PRIMARY KEY,
                nombre TEXT,
                categoria TEXT,
                precio REAL,
                stock INTEGER
            )
        """;

        try (Connection conn = DriverManager.getConnection(URL,user,password);
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Listamos los usuarios
    public List<Producto> listarProductos() {
        List<Producto> productos = new ArrayList<>();

        String sql = "SELECT * FROM productos";

        try (Connection conn = DriverManager.getConnection(URL, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Producto p = new Producto(
                        rs.getInt("num_ref"),
                        rs.getString("nombre"),
                        rs.getString("categoria"),
                        rs.getDouble("precio"),
                        rs.getInt("stock")
                );
                productos.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return productos;

    }

    // Insertamos usuarios
    public Producto insertarProducto(Producto producto) {

        String sql = "INSERT INTO productos (num_ref, nombre, categoria, precio, stock) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(URL, user,password);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, producto.getNum_ref());
            ps.setString(2, producto.getNombre());
            ps.setString(3, producto.getCategoria());
            ps.setDouble(4, producto.getPrecio());
            ps.setInt(5, producto.getStock());
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return producto;
    }

    public void eliminarProducto(int num_ref) {

        String sql = "DELETE FROM productos WHERE num_ref = ?";

        try (Connection conn = DriverManager.getConnection(URL,user,password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1,num_ref);

            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Producto actualizarProducto(int num_ref,Producto producto) {

        String sql = "UPDATE productos SET nombre = ?, categoria = ?, precio = ?, stock = ? WHERE num_ref = ?";

        try (Connection conn = DriverManager.getConnection(URL, user,password);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getCategoria());
            ps.setDouble(3, producto.getPrecio());
            ps.setInt(4, producto.getStock());
            ps.setInt(5, num_ref);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return producto;
    }

    public Producto mostrarDatosProducto(int num_ref) {

        Producto producto = null;

        String sql = "SELECT * FROM productos WHERE num_ref = ?";

        try (Connection conn = DriverManager.getConnection(URL, user, password);
            PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, num_ref);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    producto = new Producto(
                            rs.getInt("num_ref"),
                            rs.getString("nombre"),
                            rs.getString("categoria"),
                            rs.getDouble("precio"),
                            rs.getInt("stock")
                    );
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return producto;

    }

    public List<Producto> importarCSVProducto(String ruta) {

        List<Producto> importados = new ArrayList<>();

        String[] arrayAtributos = new String [5];

        try{

            FileReader fr = new FileReader(ruta);
            BufferedReader br = new BufferedReader(fr);
            String linea = br.readLine();


            while(linea != null){

                arrayAtributos = linea.split("\\|");

                int referenciaCSV = Integer.parseInt(arrayAtributos[0]);
                String nombreCSV = arrayAtributos[1];
                String categoriaCSV = arrayAtributos[2];
                double precioCSV = Double.parseDouble(arrayAtributos[3]);
                int stockCSV = Integer.parseInt(arrayAtributos[4]);

                Producto p = new Producto(referenciaCSV, nombreCSV, categoriaCSV, precioCSV, stockCSV);
                importados.add(p);

                String sql = "INSERT INTO productos (num_ref, nombre, categoria, precio, stock) VALUES (?, ?, ?, ?, ?)";

                try (Connection conn = DriverManager.getConnection(URL, user,password);
                     PreparedStatement ps = conn.prepareStatement(sql)) {

                    ps.setInt(1, referenciaCSV);
                    ps.setString(2, nombreCSV);
                    ps.setString(3, categoriaCSV);
                    ps.setDouble(4, precioCSV);
                    ps.setInt(5, stockCSV);
                    ps.executeUpdate();

                } catch (Exception e) {
                    e.printStackTrace();
                }

                linea = br.readLine();

            }

            br.close();

        } catch(IOException e){
            System.out.println(e.getMessage());
        }

        return importados;
    }

    public Producto obtenerDatosdeProductoparaVentas(int num_ref) {

        Producto producto = new Producto();

        String sql = "SELECT num_ref, precio, stock FROM productos WHERE num_ref = ?";

        try(Connection conn = DriverManager.getConnection(URL,user,password);
        PreparedStatement pst = conn.prepareStatement(sql)){

            pst.setInt(1, num_ref);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                producto.setNum_ref(rs.getInt("num_ref"));
                producto.setPrecio(rs.getDouble("precio"));
                producto.setStock(rs.getInt("stock"));
            }

        }catch(SQLException e){
            e.printStackTrace();
        }
        return producto;
    }

    public void restarStock(int num_ref ,int stockFinal) {
        String sql = "UPDATE productos SET stock = ? WHERE num_ref = ?";

        try(Connection conn = DriverManager.getConnection(URL, user,password);
        PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1, stockFinal);
            ps.setInt(2, num_ref);
            ps.executeUpdate();

        }catch(SQLException e){
            e.printStackTrace();
        }
    }
}
