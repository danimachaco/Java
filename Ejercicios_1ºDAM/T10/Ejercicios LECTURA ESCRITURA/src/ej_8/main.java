package ej_8;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class main {

    public static void crearArchivo(String nombreArchivo) {
        String[] restaurantes = {
                "El Cachopo I|Gijón|28300",
                "El Cachopo II|Gijón|28450",
                "El Cachopo III|Gijón|28625",
                "El Cachopo IV|Gijón|96325",
                "El Cachopo V|Gijón|68950",
                "El Cachopo VI|Gijón|66870"
        };

        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(nombreArchivo));

            for (int i = 0; i < restaurantes.length; i++) {
                bw.write(restaurantes[i]);
                if (i < restaurantes.length - 1) {
                    bw.newLine();
                }
            }

            bw.close();
            System.out.println("Archivo creado: " + nombreArchivo);

        } catch (IOException e) {
            System.out.println("Error al crear el archivo: " + e.getMessage());
        }
    }

    public static void filtrarPorCodigoPostal(String nombreArchivo) {
        System.out.println(" Restaurantes con CP que empieza por 6:");

        try {
            BufferedReader br = new BufferedReader(new FileReader(nombreArchivo));
            String linea = br.readLine();

            while (linea != null) {
                String[] partes = linea.split("\\|");
                if (partes.length == 3 && partes[2].charAt(0) == '6') {
                    System.out.println(linea);
                }
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Error al leer: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        String archivo = "restaurantes_auto.csv";
        crearArchivo(archivo);
        filtrarPorCodigoPostal(archivo);
    }
}
