package ej_01;

import java.io.*;

public class main {
    public static void main(String[] args) {

        String[] array1 = {"Aranjuez","Valdemoro","Chinchon","Villaconejos","Noblejas"};
        String[] array2 = {"28300","28460","28370","28360","28450"};
        String ruta = "C:\\Users\\danim\\OneDrive\\Desktop\\Programacion\\Descargas Programacion\\codigosPostales.txt";
        int contador = 1;

        try{

            FileWriter fw = new FileWriter(ruta, false);
            BufferedWriter bw = new BufferedWriter(fw);

            for(int i=0;i<array1.length;i++){
                for(int j=0;j<array2.length;j++){

                    bw.write(array1[i]+" | "+array2[i]+" | "+contador);
                    bw.newLine();

                    contador++;

                }

            }

            bw.close();

        }catch(IOException e){
            e.getMessage();
        }

    }
}
