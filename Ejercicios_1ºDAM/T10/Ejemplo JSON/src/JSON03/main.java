package JSON03;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;


public class main {
    public static void main(String[] args) {

        ObjectMapper mapper = new ObjectMapper();
        String ruta = "C:\\Users\\danim\\OneDrive\\Desktop\\Programacion\\Descargas Programacion\\codigosPostales.txt";
        String rutaJSON = "C:\\Users\\danim\\OneDrive\\Desktop\\Programacion\\Descargas Programacion\\codigosPostales.json";

        String[] array1 = new String [3];
        ArrayList<Poblacion> gente = new ArrayList<Poblacion>();

        try{

            FileReader fr = new FileReader(ruta);
            BufferedReader br = new BufferedReader(fr);
            String linea = br.readLine();


            while(linea != null){

                array1 = linea.split("\\|");
                //Se añade el contenido del documento en forma de un array de objetos
                gente.add(new Poblacion(array1[0],array1[1],array1[2]));
                linea = br.readLine();

            }

            br.close();

            System.out.println(gente);

            mapper.writeValue(new File(rutaJSON), gente);

        } catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}
