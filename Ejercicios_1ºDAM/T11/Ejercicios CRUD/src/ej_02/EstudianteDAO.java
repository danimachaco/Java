package ej_02;
import ej_01.Libro;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EstudianteDAO {

    public void crearTabla() {
        String sql = "CREATE TABLE IF NOT EXISTS estudiantes (id_estudiante INTEGER PRIMARY KEY AUTOINCREMENT, nombre TEXT,apellidos TEXT, edad INTEGER, curso TEXT)";
        try (Connection conn = ConexionSQLite.connect();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void insertar(Estudiante estudiante) {
        String sql = "INSERT INTO estudiantes (nombre, apellidos, edad, curso) VALUES (?, ?, ?, ?)";
        try (Connection conn = ej_01.ConexionSQLite.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, estudiante.getNombre());
            pstmt.setString(2, estudiante.getApellidos());
            pstmt.setInt(3, estudiante.getEdad());
            pstmt.setString(4, estudiante.getCurso());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Estudiante> obtenerTodas() {
        List<Estudiante> estudiantes = new ArrayList<>();
        String sql = "SELECT * FROM estudiantes";
        try (Connection conn = ej_01.ConexionSQLite.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                estudiantes.add(new Estudiante(rs.getInt("id_estudiante"), rs.getString("nombre"), rs.getString("apellidos"), rs.getInt("edad"), rs.getString("curso")));
            }

            for(Estudiante estudiante : estudiantes) {
                System.out.println(estudiante.getNombre() +  " " + estudiante.getApellidos() + " " + estudiante.getEdad() + " " + estudiante.getCurso());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return estudiantes;
    }

    public void actualizar(String cursoActual, String cursoNuevo) {
        String sql = "UPDATE estudiantes SET curso = ? WHERE curso = ?";
        try (Connection conn = ej_01.ConexionSQLite.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, cursoNuevo);
            pstmt.setString(2, cursoActual);

            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void eliminar(String nombre, String apellidos) {
        String sql = "DELETE FROM estudiantes WHERE nombre = ? AND apellidos = ?";
        try (Connection conn = ej_01.ConexionSQLite.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nombre);
            pstmt.setString(2, apellidos);

            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
