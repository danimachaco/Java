package JSON03;

public class Poblacion {
    String nombre;
    String cp;
    String id;

    public Poblacion(String nombre, String cp,  String id) {
        this.nombre = nombre;
        this.cp = cp;
        this.id = id;
    }

    public String getCp() {
        return cp;
    }

    public void setCp(String cp) {
        this.cp = cp;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "{" +
                "nombre='" + nombre + '\'' +
                ", cp='" + cp + '\'' +
                ", id=" + id +
                '}';
    }
}
