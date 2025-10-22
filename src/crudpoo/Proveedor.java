package src.crudpoo;

public class Proveedor {

    private static int nextId = 1;

    private final int id;
    private String nombre;
    private String contacto; // teléfono o email

    public Proveedor(String nombre, String contacto) {
        this.id = nextId++;
        this.nombre = nombre;
        this.contacto = contacto;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getContacto() {
        return contacto;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    @Override
    public String toString() {
        return "Proveedor{id=" + id + ", nombre='" + nombre + "', contacto='" + contacto + "'}";
    }
}
