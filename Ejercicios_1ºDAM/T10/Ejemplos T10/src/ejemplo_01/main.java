package ejemplo_01;

import java.io.FileWriter;
import java.io.IOException;
import java.io.FileReader;

public class main {
    public static void main(String[] args) {

        try {

            String ruta = "C:\\Users\\danim\\OneDrive\\Desktop\\Programacion\\Descargas Programacion\\holamundo.txt";
            FileReader fr = new FileReader(ruta);
            int caracter =fr.read();

            int o = 0;

            while (caracter != -1) {

//                System.out.print((char) caracter);
                caracter = fr.read();
                if (caracter == 111) {

                    o++ ;

                }

            }

            System.out.println(o);
            fr.close();

        } catch (IOException e) {

            System.err.println(e.getMessage());

        }

        try {

            String ruta = "C:\\Users\\danim\\OneDrive\\Desktop\\Programacion\\Descargas Programacion\\holamundo.txt";
            FileWriter fw = new FileWriter(ruta, false);
            fw.write("Holapirry prueba");
            fw.close();

        } catch (IOException e) {

            System.out.println(e.getMessage());

        }
    }
}
