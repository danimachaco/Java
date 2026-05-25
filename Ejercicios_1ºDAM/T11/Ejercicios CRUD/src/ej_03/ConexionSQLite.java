package ej_03;
import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionSQLite {

    private static final String URL1 = "database/ejs_CRUD";
    private static final String URL2 = "jdbc:sqlite:" + URL1;


    public static Connection connect() {
        try {
            return DriverManager.getConnection(URL2);
        } catch (SQLException e) {
            throw new RuntimeException("Error al conectar con la base de datos", e);
        }
    }

    public boolean conexionCorrecta(){
        File file = new File(URL1);

        if (!file.exists()){
            return false;
        }
        else{
            return true;
        }
    }
}
