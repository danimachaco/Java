package JSON02;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;

public class main {
    public static double media (Vehiculo[] vehiculos) {
        double suma = 0;
        for(Vehiculo vehiculo : vehiculos) {

            suma = suma + vehiculo.getPrecio();

        }
        return suma / vehiculos.length;
    }

    public static void main(String[] args) {

        String ruta = "C:\\Users\\danim\\OneDrive\\Desktop\\Programacion\\Descargas Programacion\\vehiculo.json";

        try{

            ObjectMapper objectMapper = new ObjectMapper();
            Vehiculo[] objvehiculo = objectMapper.readValue(new File(ruta), Vehiculo[].class);

            int[] anios = new int[objvehiculo.length];
            int contador = 0;

            int a2016 = 0;
            int a2017 = 0;
            int a2018 = 0;
            int a2019 = 0;
            int a2020 = 0;

            for (Vehiculo vehiculo : objvehiculo) {

                switch(vehiculo.getAnio()){
                    case 2016:
                        a2016++;
                        break;
                    case 2017:
                        a2017++;
                        break;
                    case 2018:
                        a2018++;
                        break;
                    case 2019:
                        a2019++;
                        break;
                    case 2020:
                        a2020++;
                        break;
                };
            }

//            for(int i = 0; i < anios.length; i++){
//
//                switch(anios[i]){
//
//                    case 2016:
//                        a2016++;
//                        break;
//                    case 2017:
//                        a2017++;
//                        break;
//                    case 2018:
//                        a2018++;
//                        break;
//                    case 2019:
//                        a2019++;
//                        break;
//                    case 2020:
//                        a2020++;
//                        break;
//                }
//            }

            System.out.println("2016 (" + a2016 + " modelos)");
            System.out.println("2017 (" + a2017 + " modelos)");
            System.out.println("2018 (" + a2018 + " modelos)");
            System.out.println("2019 (" + a2019 + " modelos)");
            System.out.println("2020 (" + a2020 + " modelos)");

            System.out.println("----------------");

            System.out.println("Media de los precios: " + media(objvehiculo));

        }catch(Exception e){

            System.out.println(e.getMessage());

        }
    }
}
