package ej_03;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO {

    public void crearTablaPedido() {
        String sql = """
            CREATE TABLE IF NOT EXISTS pedidos (
                id_pedido INTEGER PRIMARY KEY AUTOINCREMENT,
                id_producto INTEGER,
                cantidad INTEGER,
                fecha TEXT,
                FOREIGN KEY (id_producto) REFERENCES productos(id_producto)
            )
        """;

        try (Connection con = ConexionSQLite.connect();
             Statement st = con.createStatement()) {
            st.execute(sql);
        } catch (SQLException e) {
            e.getMessage();
        }
    }

    public void insertarPedido(Pedido p) {
        String sql = "INSERT INTO pedidos (id_producto, cantidad, fecha) VALUES (?, ?, ?)";

        try (Connection con = ConexionSQLite.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(2, p.getCantidad());
            ps.setString(3, p.getFecha());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.getMessage();
        }
    }

    public List<Pedido> mostrarPedidos() {
        List<Pedido> pedidos = new ArrayList<>();

        String sql = """
            SELECT p.id_pedido, pr.nombre, p.cantidad, p.fecha
            FROM pedidos p
            JOIN productos pr ON p.id_producto = pr.id_producto
        """;

        try (Connection con = ConexionSQLite.connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {


            while (rs.next()) {
                pedidos.add(new Pedido(rs.getInt("id"), rs.getInt("id_producto"),rs.getString("fecha"), rs.getInt("cantidad")));
            }

            for(Pedido pedido : pedidos) {
                System.out.println(pedido.getCantidad() + " " + pedido.getFecha());
            }

        } catch (SQLException e) {
            e.getMessage();
        }

        return pedidos;
    }

    public void eliminarPedido(int id) {
        String sql = "DELETE FROM pedidos WHERE id_pedido = ?";

        try (Connection con = ConexionSQLite.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.getMessage();
        }
    }

}
