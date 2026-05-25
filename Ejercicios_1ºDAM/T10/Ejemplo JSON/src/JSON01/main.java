package JSON01;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;

public class main {
    public static void main(String[] args) throws IOException {

        //SERIALIZAR DE OBJETO A FICHERO
        ObjectMapper objectMapper = new ObjectMapper();

//        try {
//            // Crear JSON desde un objeto
//            Usuario usuario = new Usuario("Carlos López", 28, "carlos@example.com");
//            String ruta = "C:\\Users\\danim\\OneDrive\\Desktop\\Programacion\\Descargas Programacion\\usuario.json";
//            objectMapper.writeValue(new File(ruta), usuario);
//            System.out.println("Archivo JSON creado correctamente.");
//        } catch(IOException e) {
//            System.out.println(e.getMessage());
//        }

        //DESERIALIZAR DE FICHERO A OBJETO
        try{

            String ruta = "C:\\Users\\danim\\OneDrive\\Desktop\\Programacion\\Descargas Programacion\\usuario.json";
            Usuario usuario = objectMapper.readValue(new File(ruta), Usuario.class);
            System.out.println("Datos del usuario:");
            System.out.println(usuario);

        } catch (IOException e) {

            System.out.println(e.getMessage());

        }
    }
}
