package ej_5;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        String nombreArchivo = "restaurantes.csv";
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Añadir nuevo restaurante ===");
        System.out.print("Nombre del restaurante: ");
        String nombre = sc.nextLine();

        System.out.print("Ciudad: ");
        String ciudad = sc.nextLine();

        System.out.print("Código postal: ");
        String cp = sc.nextLine();

        String nuevaLinea = nombre + "|" + ciudad + "|" + cp;

        try {
            // true = modo append, no sobreescribe el archivo
            FileWriter fw = new FileWriter(nombreArchivo, true);
            fw.write(" " + nuevaLinea);
            fw.close();

            System.out.println(" Restaurante añadido correctamente.");
            System.out.println(" Contenido actual del archivo:");
            mostrarArchivo(nombreArchivo);

        } catch (IOException e) {
            System.out.println("Error al escribir en el archivo: " + e.getMessage());
        }

        sc.close();
    }

    public static void mostrarArchivo(String archivo) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(archivo));
            String linea = br.readLine();
            while (linea != null) {
                if (!linea.isEmpty()) {
                    System.out.println(linea);
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error al leer: " + e.getMessage());
        }
    }
}
