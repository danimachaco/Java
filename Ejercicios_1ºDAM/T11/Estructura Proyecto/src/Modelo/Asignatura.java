package Modelo;

public class Asignatura {
    private int idAsignatura;
    private String nombre;

    public Asignatura(int idAsignatura, String nombre) {
        this.idAsignatura = idAsignatura;
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getIdAsignatura() {
        return idAsignatura;
    }

    public void setIdAsignatura(int idAsignatura) {
        this.idAsignatura = idAsignatura;
    }

    @Override
    public String toString() {
        return "{" +
                "idAsignatura=" + idAsignatura +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
