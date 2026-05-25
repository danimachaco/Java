package ej_03;
import ej_02.Estudiante;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    public void crearTablaProducto() {
        String sql = """
            CREATE TABLE IF NOT EXISTS productos (
                id_producto INTEGER PRIMARY KEY AUTOINCREMENT,
                nombre TEXT NOT NULL,
                descripcion TEXT,
                precio REAL,
                stock INTEGER
            )
        """;

        try (Connection con = ConexionSQLite.connect();
             Statement st = con.createStatement()) {
            st.execute(sql);
        } catch (SQLException e) {
            e.getMessage();
        }
    }

    public void insertarProducto(Producto p) {
        String sql = "INSERT INTO productos (nombre, descripcion, precio, stock) VALUES (?, ?, ?, ?)";

        try (Connection con = ConexionSQLite.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setString(2, p.getDescripcion());
            ps.setDouble(3, p.getPrecio());
            ps.setInt(4, p.getStock());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.getMessage();
        }
    }

    public List<Producto> mostrarProductos() {
        List<Producto> productos = new ArrayList<>();

        String sql = "SELECT * FROM productos";

        try (Connection con = ConexionSQLite.connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                productos.add(new Producto(rs.getInt("id"),rs.getString("nombre"), rs.getString("descripcion"),rs.getDouble("precio"), rs.getInt("stock")));
            }

            for(Producto producto : productos) {
                System.out.println(producto.getNombre() +  " " + producto.getDescripcion() + " " + producto.getPrecio() + " " + producto.getStock());
            }

        } catch (SQLException e) {
            e.getMessage();
        }

        return productos;
    }

    public void actualizarProducto(int id, double precio, int stock) {
        String sql = "UPDATE productos SET precio = ?, stock = ? WHERE id_producto = ?";

        try (Connection con = ConexionSQLite.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, precio);
            ps.setInt(2, stock);
            ps.setInt(3, id);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.getMessage();
        }
    }

    public void eliminarProducto(String nombre) {
        String sql = "DELETE FROM productos WHERE nombre = ?";

        try (Connection con = ConexionSQLite.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombre);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.getMessage();
        }
    }


}
