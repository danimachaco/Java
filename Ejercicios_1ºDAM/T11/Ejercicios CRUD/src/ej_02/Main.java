package ej_02;

import ej_01.Libro;
import ej_01.LibroDAO;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        EstudianteDAO dao = new EstudianteDAO();
        dao.crearTabla();

        System.out.println("---Gestion de Estudiantes---");
        System.out.println("1. Agregar estudiante");
        System.out.println("2. Mostrar estudiantes");
        System.out.println("3. Actualizar curso de estudiante");
        System.out.println("4. Eliminar estudiante");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opción:");

        try{

            Scanner sc = new Scanner(System.in);
            int opcion = sc.nextInt();

            while (opcion != 5) {

                switch (opcion) {
                    case 1:
                        System.out.println("");
                        System.out.println("---Agregar estudiante---");

                        System.out.println("Nombre del estudiante:");
                        String vNombre = sc.next();
                        sc.nextLine();

                        System.out.println("Apellidos del estudiante:");
                        String vApellidos = sc.next();

                        System.out.println("Edad del estudiante:");
                        int vEdad = sc.nextInt();

                        System.out.println("Curso del estudiante:");
                        String vCurso = sc.next();

                        Estudiante e = new Estudiante(1, vNombre, vApellidos, vEdad, vCurso);

                        dao.insertar(e);
                        break;

                    case 2:
                        System.out.println("");
                        System.out.println("Mostrar estudiantes:");

                        dao.obtenerTodas();
                        break;

                    case 3:
                        System.out.println("");
                        System.out.println("Actualizar curso de estudiante:");

                        System.out.println("Curso del estudiante:");
                        String cursoActual = sc.next();

                        System.out.println("Curso nuevo del estudiante:");
                        String cursoNuevo = sc.next();

                        dao.actualizar(cursoActual,cursoNuevo);
                        break;

                    case 4:
                        System.out.println("");
                        System.out.println("Eliminar estudiante:");

                        System.out.println("Nombre del estudiante:");
                        String nombreB = sc.next();

                        System.out.println("Apellidos del estudiante:");
                        String apellidosB = sc.next();

                        dao.eliminar(nombreB,apellidosB);
                        break;

                    default:
                        System.out.println("Opcion no valida");
                        break;
                }

                System.out.println("");
                System.out.println("---Gestion de Estudiantes---");
                System.out.println("1. Agregar estudiante");
                System.out.println("2. Mostrar estudiantes");
                System.out.println("3. Actualizar curso de estudiante");
                System.out.println("4. Eliminar estudiante");
                System.out.println("5. Salir");
                System.out.print("Seleccione una opción:");

                opcion = sc.nextInt();

            }

            System.out.println("");
            System.out.println("Hijo puta");

        }catch(Exception e){
            System.err.println(e.getMessage());
        }

    }
}
