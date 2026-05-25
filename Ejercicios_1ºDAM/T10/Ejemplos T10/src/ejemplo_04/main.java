package ejemplo_04;

import java.io.IOException;
import java.io.BufferedOutputStream;
//import.java.io.BufferedInputStream;
import java.io.FileOutputStream;
import java.io.FileInputStream;

public class main {
    public static void main(String[] args){

        String ruta = "C:\\Users\\danim\\OneDrive\\Desktop\\Programacion\\Descargas Programacion\\Ejemplo4.bin";

        try {

            long inicio = System.currentTimeMillis();
            FileOutputStream fos = new FileOutputStream(ruta);
            BufferedOutputStream bos = new BufferedOutputStream(fos);

            for (int i = 0; i < 1_000_000; i++) {

                bos.write(i);

            }

            bos.close(); // <--aquí se vacía el buffer
            long fin = System.currentTimeMillis();

            System.out.println("Con buffer: " + (fin -inicio) + " ms");

        } catch (IOException e) {
            System.out.print(e.getMessage());
        }

        try {
            FileInputStream fis = new FileInputStream(ruta);
            int byteLeido = fis.read();

            while (byteLeido != -1) {

                System.out.print((char)byteLeido);
                byteLeido = fis.read();

            }

            fis.close();

        } catch (IOException e) {
            System.out.print(e.getMessage());
        }
    }
}
