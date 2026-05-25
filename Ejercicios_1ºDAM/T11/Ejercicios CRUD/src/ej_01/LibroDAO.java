package ej_01;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LibroDAO {

    public void crearTabla() {
        String sql = "CREATE TABLE IF NOT EXISTS libros (id_libro INTEGER PRIMARY KEY AUTOINCREMENT, titulo TEXT,autor TEXT, anio INTEGER)";
        try (Connection conn = ConexionSQLite.connect();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void insertar(Libro libro) {
        String sql = "INSERT INTO libros (titulo, autor, anio) VALUES (?, ?, ?)";
        try (Connection conn = ConexionSQLite.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, libro.getTitulo());
            pstmt.setString(2, libro.getAutor());
            pstmt.setInt(3, libro.getAnio());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Libro> obtenerTodas() {
        List<Libro> libros = new ArrayList<>();
        String sql = "SELECT * FROM libros";
        try (Connection conn = ConexionSQLite.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                libros.add(new Libro(rs.getInt("id_libro"), rs.getString("titulo"), rs.getString("autor"), rs.getInt("anio")));
            }

            for(Libro libro : libros) {
                System.out.println(libro.getTitulo() +  " " + libro.getAutor() + " " + libro.getAnio());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return libros;
    }

    public void actualizar(int anioActual, int anioNuevo) {
        String sql = "UPDATE libros SET anio = ? WHERE anio = ?";
        try (Connection conn = ConexionSQLite.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, anioNuevo);
            pstmt.setInt(2, anioActual);

            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void eliminar(String titulo) {
        String sql = "DELETE FROM libros WHERE titulo = ?";
        try (Connection conn = ConexionSQLite.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, titulo);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
