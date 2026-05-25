import Config.ConexionSQLite;
import Modelo.Alumno;
import Modelo.Asignatura;
import Repositorio.AlumnoDAO;
import Repositorio.AsignaturaDAO;

public class main {
    public static void main(String[] args) {


        ConexionSQLite objconexion = new ConexionSQLite();
        boolean resultado = objconexion.esConexionCorrecta();

        if (resultado) {
            AlumnoDAO objAlumnoDAO = new AlumnoDAO();
            objAlumnoDAO.crearTablaAlumno();
            AsignaturaDAO objAsignaturaDAO = new AsignaturaDAO();

            //Creamos los objetos de alumnos y asignaturas
            Alumno objALumno1 = new Alumno(1,"Pepe",50);
            Alumno objALumno2 = new Alumno(1,"Pablo",30);
            Alumno objALumno3 = new Alumno(2,"Pirry",28);

            Asignatura objAsignatura1 = new Asignatura(1,"BBDD");
            Asignatura objAsignatura2 = new Asignatura(2,"LM");

            //LLamamos al metodo insertar
//            objAlumnoDAO.insertar(objALumno1);
//            objAlumnoDAO.insertar(objALumno2);
//            objAlumnoDAO.insertar(objALumno3);
//
//            objAsignaturaDAO.insertar(objAsignatura1);
//            objAsignaturaDAO.insertar(objAsignatura2);

            //Mostramos los registros
            objAlumnoDAO.mostrarRegistrosAlumno();
            System.out.println(" ");
            objAsignaturaDAO.mostrarRegistrosAsignatura();

           System.out.println("Conexion correcta");
        }
        else {
            System.out.println("Conexion incorrecta");
        }
    }
}
