package ejemplo_08;
import java.io.*;

public class main {
    public static void main(String[] args) {

        // Objeto a serializar
        Persona persona = new Persona("Juan", 30);
        // Serialización
        try {
            FileOutputStream fos = new FileOutputStream("C:\\Users\\danim\\OneDrive\\Desktop\\Programacion\\Descargas Programacion\\persona.ser");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(persona);
            System.out.println("Objeto serializado.");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        // Deserialización
        try
        {
            FileInputStream fis = new FileInputStream("C:\\Users\\danim\\OneDrive\\Desktop\\Programacion\\Descargas Programacion\\persona.ser");
            ObjectInputStream ois = new ObjectInputStream(fis);
            Persona personaDeserializada = (Persona) ois.readObject();
            System.out.println("Objeto deserializado: " + personaDeserializada);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }

    }
}
