package ejemplo_08;
import java.io.*;

public class Persona implements Serializable {

    private static final long serialVersionUID = 1L;
    String nombre;
    int edad;
    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
    @Override
    public String toString() {
        return "Persona{" + "nombre='" + nombre + '\'' + ", edad=" + edad + '}';
    }

}
