package Modelo;

public class Alumno {
    private int idALumno;
    private String nombre;
    private int edad;

    public Alumno(int idALumno, String nombre, int edad) {
        this.idALumno = idALumno;
        this.nombre = nombre;
        this.edad = edad;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getIdALumno() {
        return idALumno;
    }

    public void setIdALumno(int idALumno) {
        this.idALumno = idALumno;
    }

    @Override
    public String toString() {
        return "{" +
                "idALumno=" + idALumno +
                ", nombre='" + nombre + '\'' +
                ", edad=" + edad +
                '}';
    }
}
