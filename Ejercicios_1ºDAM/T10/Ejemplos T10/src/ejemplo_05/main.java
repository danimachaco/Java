package ejemplo_05;

import java.io.IOException;
import java.io.File;
public class main {
    public static void main(String[] args) {
        // Ruta del archivo o directorio a verificar
        String filepath = "C:\\Users\\danim\\OneDrive\\Desktop\\Programacion\\Descargas Programacion\\holamundo.txt";
        // Crear un objeto File
        File file = new File(filepath);
        // Verificar si el archivo o directorio existe
        if (file.exists()) {
            System.out.println("El archivo/directorio existe.");
            // Verificar si es un archivo
            if (file.isFile()) {
                System.out.println("Es un archivo.");
                System.out.println("Tamaño: " + file.length() + " bytes fecha de modificacion" + file.lastModified());
            }
            // Verificar si es un directorio
            if (file.isDirectory()) {
                System.out.println("Es un directorio.");
            }
        } else {
            System.out.println("El archivo/directorio no existe.");

        }

    }
}
