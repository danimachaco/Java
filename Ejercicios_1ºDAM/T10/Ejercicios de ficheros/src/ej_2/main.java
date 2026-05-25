package ej_2;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ruta: ");
        String ruta = sc.nextLine();

        System.out.print("Nombre del proyecto: ");
        String nombreProyecto = sc.nextLine();

        File proyectoDir = new File(ruta + "/" + nombreProyecto);

        // Si ya existe el proyecto, hacemos backup
        if (proyectoDir.exists()) {
            File cambio = new File(ruta + "/" + nombreProyecto + "_backup");
            boolean renombrado = proyectoDir.renameTo(cambio);
            if (renombrado) {
                System.out.println("Proyecto existente renombrado a: " + cambio.getAbsolutePath());
            }
        }

        // Creamos la carpeta del proyecto y las subcarpetas src y data
        File srcDir = new File(proyectoDir, "src");
        File dataDir = new File(proyectoDir, "data");

        srcDir.mkdirs();  // mkdirs crea también los padres si no existen
        dataDir.mkdirs();

        System.out.println("Creado: " + proyectoDir.getAbsolutePath());
        System.out.println("Creado: " + srcDir.getAbsolutePath());
        System.out.println("Creado: " + dataDir.getAbsolutePath());


        System.out.println("Ruta del proyecto (getPath): " + proyectoDir.getPath());

        sc.close();
    }
}
