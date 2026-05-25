package ej_1;

import java.io.FileWriter;
import java.io.IOException;

public class main {
    public static void main(String[] args) {

        String ruta = "C:\\Users\\danim\\OneDrive\\Desktop\\Programacion\\Descargas Programacion\\ej01NumerosNaturales.txt";

        try{

            FileWriter fw = new FileWriter(ruta,false);

//            for(int i = 1; i <= 10; i++) {
//                fw.write(i);
//            }
            fw.write("1 2 3 4 5 6 7 8 9 10");

            fw.close();

        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}
