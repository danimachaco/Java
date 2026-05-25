package ej_3;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce una ruta: ");
        String ruta = sc.nextLine();

        File f = new File(ruta);

        if (!f.exists()) {
            System.out.println("Error: la ruta no existe.");
            sc.close();
            return;
        }


        if (f.isFile()) {
            // Es un archivo: mostramos sus datos
            System.out.println("\n--- Información del archivo ---");
            System.out.println("Nombre: " + f.getName());
            System.out.println("Ruta absoluta: " + f.getAbsolutePath());
            System.out.println("Tamaño: " + f.length() + " bytes");
            System.out.println("Última modificación: " + f.lastModified());

        } else if (f.isDirectory()) {
            // Es un directorio: listamos su contenido
            System.out.println("\n--- Contenido del directorio: " + f.getAbsolutePath() + " ---");
            File[] contenido = f.listFiles();

            if (contenido == null || contenido.length == 0) {
                System.out.println("El directorio está vacío.");
            } else {
                for (File entrada : contenido) {
                    String tipo = entrada.isDirectory() ? "[DIR]" : "[FICHERO]";
                    String tamano = entrada.isFile() ? " (" + entrada.length() + " bytes)" : "";
                    long fecha = entrada.lastModified();
                    System.out.println(tipo + " " + entrada.getName() + tamano + ", mod: " + fecha);
                }
            }
        }

        sc.close();


    }

}
