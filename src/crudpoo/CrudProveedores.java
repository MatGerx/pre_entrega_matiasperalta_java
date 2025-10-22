package src.crudpoo;

import java.util.ArrayList;

public class CrudProveedores extends CrudConsola<Proveedor> {

    private final ArrayList<Proveedor> proveedores;

    public CrudProveedores(ArrayList<Proveedor> proveedores) {
        this.proveedores = proveedores;
    }

    @Override
    public void crear() {
        String nombre = leerTexto("Nombre del proveedor: ");
        String contacto = leerTexto("Contacto (teléfono/email): ");
        proveedores.add(new Proveedor(nombre, contacto));
        System.out.println("Proveedor creado.");
    }

    @Override
    public void listar() {
        if (proveedores.isEmpty()) {
            System.out.println("(sin proveedores)");
        } else {
            for (Proveedor p : proveedores) {
                System.out.println(p);
            }
        }
    }

    @Override
    public void actualizar() {
        int id = leerEntero("Id del proveedor: ");
        for (Proveedor p : proveedores) {
            if (p.getId() == id) {
                String nuevoNombre = leerTexto("Nuevo nombre: ");
                String nuevoContacto = leerTexto("Nuevo contacto: ");
                p.setNombre(nuevoNombre);
                p.setContacto(nuevoContacto);
                System.out.println("Actualizado: " + p);
                return;
            }
        }
        System.out.println("No se encontró proveedor con id " + id);
    }

    @Override
    public void eliminar() {
        int id = leerEntero("Id del proveedor a eliminar: ");
        boolean eliminado = proveedores.removeIf(p -> p.getId() == id);
        System.out.println(eliminado ? "Proveedor eliminado." : "No existía ese id.");
    }
}
