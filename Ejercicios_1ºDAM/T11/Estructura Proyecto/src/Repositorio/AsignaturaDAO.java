package Repositorio;

import Config.ConexionSQLite;
import Modelo.Alumno;
import Modelo.Asignatura;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AsignaturaDAO {

    public void insertar(Asignatura asignatura) {
        String sql = "INSERT INTO Tabla_Asignatura (nombre) VALUES (?)";
        try (Connection conn = ConexionSQLite.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, asignatura.getNombre());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void mostrarRegistrosAsignatura() {
//        List<Asignatura> asignaturas = new ArrayList<>();
        String sql = "SELECT * FROM Tabla_Asignatura";
        try (Connection conn = ConexionSQLite.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println(new Asignatura(rs.getInt("idAsignatura"), rs.getString("nombre")));
            }

//            for(Asignatura asignatura : asignaturas) {
//                System.out.println(asignatura.getIdAsignatura() + " " + asignatura.getNombre());
//            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
//        return asignaturas;
    }

}
