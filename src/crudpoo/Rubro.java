package src.crudpoo;

public class Rubro {

    private static int nextId = 1;

    private final int id;
    private String nombre;

    public Rubro(String nombre) {
        this.id = nextId++;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Rubro{id=" + id + ", nombre='" + nombre + "'}";
    }
}
