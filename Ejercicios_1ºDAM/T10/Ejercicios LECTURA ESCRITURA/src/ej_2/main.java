package ej_2;

import java.io.FileWriter;
import java.io.IOException;

public class main {
    public static void main(String[] args) {

        String [] array = {"uno","dos","tres"};

        escribirArchivo(array);

    }

    public static void escribirArchivo(String [] numeros){

        String ruta = "C:\\Users\\danim\\OneDrive\\Desktop\\Programacion\\Descargas Programacion\\ej02NumerosNaturales.txt";

        try{

            FileWriter fw = new FileWriter(ruta,false);

            for(int i=0;i<numeros.length;i++){
                fw.write(numeros[i]);
                fw.write("|");
            }

            fw.close();

        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}
