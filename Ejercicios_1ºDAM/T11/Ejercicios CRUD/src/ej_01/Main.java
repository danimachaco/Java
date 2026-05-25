package ej_01;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        LibroDAO dao = new LibroDAO();
        dao.crearTabla();

        System.out.println("---Gestion de Biblioteca---");
        System.out.println("1. Agregar libro");
        System.out.println("2. Mostrar libros");
        System.out.println("3. Actualizar año de libro");
        System.out.println("4. Eliminar libro");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opción:");

        try{

            Scanner sc = new Scanner(System.in);
            int opcion = sc.nextInt();

            while (opcion != 5) {

                switch (opcion) {
                    case 1:
                        System.out.println("");
                        System.out.println("---Agregar libro---");

                        System.out.println("Titulo del libro:");
                        String vTitulo = sc.next();
                        sc.nextLine();

                        System.out.println("Autor del libro:");
                        String vAutor = sc.next();

                        System.out.println("Año del libro:");
                        int vAnio = sc.nextInt();

                        Libro l = new Libro(0, vTitulo, vAutor, vAnio);

                        dao.insertar(l);
                    break;

                    case 2:
                        System.out.println("");
                        System.out.println("Mostrar libros:");

                        dao.obtenerTodas();
                    break;

                    case 3:
                        System.out.println("");
                        System.out.println("Actualizar año del libro:");

                        System.out.println("Año del libro:");
                        int anioActual = sc.nextInt();

                        System.out.println("Año nuevo del libro:");
                        int anioNuevo = sc.nextInt();

                        dao.actualizar(anioActual,anioNuevo);
                    break;

                    case 4:
                        System.out.println("");
                        System.out.println("Eliminar libro:");

                        System.out.println("Titulo del libro:");
                        String tituloB = sc.next();

                        dao.eliminar(tituloB);
                    break;

                    default:
                        System.out.println("Opcion no valida");
                    break;
                }

                System.out.println("");
                System.out.println("---Gestion de Biblioteca---");
                System.out.println("1. Agregar libro");
                System.out.println("2. Mostrar libros");
                System.out.println("3. Actualizar año de libro");
                System.out.println("4. Eliminar libro");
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
