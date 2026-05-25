package ej_4;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class main {
    public static void main(String[] args) {
        String nombre = "restaurantes.csv";

        try {
            BufferedReader br = new BufferedReader(new FileReader(nombre));
            String linea;

            System.out.println("Restaurantes con código postal que empieza por 6:");

            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split("\\|");

                if (partes.length == 3) {
                    String codigoPostal = partes[2].trim();
                    if (codigoPostal.startsWith("6")) {
                        System.out.println(linea);
                    }
                }
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }


}
