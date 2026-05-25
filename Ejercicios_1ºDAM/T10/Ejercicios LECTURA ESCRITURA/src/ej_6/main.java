package ej_6;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class main {

    public static void main(String[] args) {
        String nombre = "ej07NumerosNaturales.csv";

        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(nombre));

            for (int i = 1; i <= 10; i++) {
                if (i < 10) {
                    bw.write(i + " ");
                } else {
                    bw.write(String.valueOf(i));
                }
            }

            bw.close();
            System.out.println("Archivo creado correctamente: " + nombre);

        } catch (IOException e) {
            System.out.println("Error al escribir: " + e.getMessage());
        }
    }
}
