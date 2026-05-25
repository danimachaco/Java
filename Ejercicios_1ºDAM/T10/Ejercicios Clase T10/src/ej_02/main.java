package ej_02;

import java.io.BufferedReader;

import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;

public class main {
    public static void main(String[] args) {

        String ruta = "C:\\Users\\danim\\OneDrive\\Desktop\\Programacion\\Descargas Programacion\\codigosPostales.txt";

        try{

            FileReader fr = new FileReader(ruta);
            BufferedReader br = new BufferedReader(fr);
            String linea = br.readLine();
            String[] array1 = new String[3];
            String[] array2 = new String[25];
            int contador = 0;

            while(linea != null){

                //De esta manera separamos las lineas del documento
                array1 = linea.split("\\|");

                linea = br.readLine();
                array2[contador]=array1[1];
                contador++;
            }

            double suma = 0;
            for (int i=0; i<array2.length; i++){
                suma = suma + Double.parseDouble(array2[i]);
            }
            
            System.out.println(Arrays.toString(array2));
            System.out.println("Media de codigo postal : " + suma/contador);

            br.close();

        } catch(IOException e){

            System.out.println(e.getMessage());

        }


    }
}
