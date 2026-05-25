package ej_3;

import java.io.FileReader;
import java.io.IOException;

public class main {

    public static void leerArchivo(String nombreArchivo) {
        try {
            FileReader fr = new FileReader(nombreArchivo);
            String cadena = "";
            int caracter;

            while ((caracter = fr.read()) != -1) {
                char c = (char) caracter;

                if (c == '|') {
                    System.out.println(cadena);
                    cadena = "";
                } else {
                    cadena += c;
                }
            }

            if (!cadena.isEmpty()) {
                System.out.println(cadena);
            }

            fr.close();

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        leerArchivo("ej02PruebaArray.csv");
    }
}