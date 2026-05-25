package ejemplo_03;

import java.io.IOException;
import java.io.FileInputStream;
import java.io.FileOutputStream;



public class main {
    public static void main(String[] args){

        String ruta = "C:\\Users\\danim\\OneDrive\\Desktop\\Programacion\\Descargas Programacion\\Ejemplo3.bin";

        try {

            FileInputStream fis = new FileInputStream(ruta);
            int byteLeido = fis.read();

            while (byteLeido != -1) {

                System.out.print((char)byteLeido);
                byteLeido = fis.read();

            }
            fis.close();
        } catch (IOException e) {
            System.err.print(e.getMessage());
        }

//        try {
//            FileOutputStream fos = new FileOutputStream(ruta);
//            byte[] datos = { 65, 66, 67 }; // Ejemplo: bytes que representan caracteres ASCII
//            fos.write(datos);
//            fos.close();
//        } catch (IOException e) {
//        }

    }
}
