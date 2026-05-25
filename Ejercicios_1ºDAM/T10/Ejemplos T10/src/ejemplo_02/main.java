package ejemplo_02;

import java.io.IOException;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedWriter;
import java.io.BufferedReader;


public class main {
    public static void main(String[] args) {

        String ruta = "C:\\Users\\danim\\OneDrive\\Desktop\\Programacion\\Descargas Programacion\\Ejemplo2.txt";

        try {

            FileWriter fw = new FileWriter(ruta, false);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write("Línea 1");
            bw.newLine(); // Agrega un salto de línea
            bw.newLine(); // Agrega un salto de línea
            bw.write("Línea 2");
            bw.close();
            bw.newLine(); // Agrega un salto de línea

        } catch (IOException e) {
            System.out.print(e.getMessage());
        }

        try {
            FileReader fr = new FileReader(ruta);
            BufferedReader br = new BufferedReader(fr);

            String linea = br.readLine();

            while (linea != null) {
                System.out.println(linea);
                linea = br.readLine();
            }

            br.close();

        } catch (IOException e) {
            System.err.print(e.getMessage());
        }
    }
}
