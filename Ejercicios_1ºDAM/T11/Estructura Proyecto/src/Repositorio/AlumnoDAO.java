package Repositorio;

import Config.ConexionSQLite;
import Modelo.Alumno;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlumnoDAO {

    public void crearTablaAlumno() {
        String sql = "CREATE TABLE IF NOT EXISTS Tabla_Alumno (idAlumno INTEGER PRIMARY KEY AUTOINCREMENT, nombre TEXT, edad INTEGER)";
        try (Connection conn = ConexionSQLite.connect();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void insertar(Alumno alumno) {
        String sql = "INSERT INTO Tabla_Alumno (nombre, edad) VALUES (?, ?)";
        try (Connection conn = ConexionSQLite.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, alumno.getNombre());
            pstmt.setInt(2, alumno.getEdad());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Alumno> mostrarRegistrosAlumno() {
        List<Alumno> alumnos = new ArrayList<>();
        String sql = "SELECT * FROM Tabla_Alumno";
        try (Connection conn = ConexionSQLite.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                alumnos.add(new Alumno(rs.getInt("idAlumno"), rs.getString("nombre"), rs.getInt("edad")));
            }

            for(Alumno alumno : alumnos) {
                System.out.println(alumno.getIdALumno() + " " + alumno.getNombre() +  " " +  alumno.getEdad());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return alumnos;
    }
}
