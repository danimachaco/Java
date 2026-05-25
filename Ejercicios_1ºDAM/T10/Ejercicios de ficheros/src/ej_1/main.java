package ej_1;

import java.io.File;
import java.util.Date;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce una ruta:");
        String ruta = sc.nextLine();

        File f = new File(ruta);
        File[] archivos = f.listFiles();

        int umbral = 5;


        if (f.isFile()) {

            System.out.println("No es un directorio");

        }
        else {

            System.out.println("===CONTENIDO DEL DIRECTORIO=== " + ruta);

            for(File f2 : archivos){

                long fecha = f.lastModified();

                Date fechaModificacion = new Date(fecha);

                if(f2.length() < umbral){

                    System.out.println(f2.getName() + "                " + fechaModificacion);

                    System.out.println("Quieres borrar estos archivos?");
                    String borrar = sc.nextLine();

                    if (borrar.equals("S")){

                        f2.delete();

                    }
                }
            }

            System.out.println("Archivos restantes: ");

            for(File f3 : archivos){

                long fecha2 = f.lastModified();
                Date fechaModificacion2 = new Date(fecha2);

                System.out.println(f3.getName() + "                " + fechaModificacion2);

            }
        }
    }
}
