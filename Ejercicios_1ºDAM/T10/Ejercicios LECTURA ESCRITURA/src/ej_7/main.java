package ej_7;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class main {

    public static void escribirArray(String[] array) {
        String nombre = "ej07PruebaArray.csv";

        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(nombre));

            for (int i = 0; i < array.length; i++) {
                if (i < array.length - 1) {
                    bw.write(array[i] + "|");
                } else {
                    bw.write(array[i]);
                }
            }

            bw.close();
            System.out.println("Archivo generado: " + nombre);

        } catch (IOException e) {
            System.out.println("Error al escribir: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        String[] cadenas = {"Uno", "Dos", "Tres"};
        escribirArray(cadenas);
    }


}
