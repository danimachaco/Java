package ej_04;

import java.io.File;
import java.io.IOException;

public class main {
    public static void recorrerDirectorio(File directorio){

        File[] archivos = directorio.listFiles();

        for(File f : archivos){

            System.out.println(f.getName());
            System.out.println(f.length());

            if(f.isDirectory()){
                recorrerDirectorio(f);
            }
        }
    }

    public static void main(String[] args) {

        int contadorCarpeta = 1;
        int contadorSubcarpeta = 1;
        int contadorFicheros = 1;
        File ruta =new File("C:\\Users\\danim\\OneDrive\\Desktop\\Programacion\\Descargas Programacion") ;

        try{

            for (int i = 0;i<5;i++){

                for (int j = 0;j<5;j++){

                    for (int k = 0;k<5;k++){

                        File f = new File("C:\\Users\\danim\\OneDrive\\Desktop\\Programacion\\Descargas Programacion\\carpeta"+contadorCarpeta+"\\subcarpeta"+contadorSubcarpeta+"\\fichero"+contadorFicheros+".txt");

                        contadorFicheros++;
                    }
                    contadorSubcarpeta++;
                    contadorFicheros = 1;
                }
                contadorCarpeta++;
                contadorSubcarpeta = 1;
            }

            recorrerDirectorio(ruta);

        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}
