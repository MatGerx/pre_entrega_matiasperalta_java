package src.crudpoo;

import java.util.ArrayList;

public class CrudMarcas extends CrudConsola<Marca> {

    private final ArrayList<Marca> marcas;

    public CrudMarcas(ArrayList<Marca> marcas) {
        this.marcas = marcas;
    }

    @Override
    public void crear() {
        String nombre = leerTexto("Nombre de la marca: ");
        marcas.add(new Marca(nombre));
        System.out.println("Marca creada.");
    }

    @Override
    public void listar() {
        if (marcas.isEmpty()) {
            System.out.println("(sin marcas)");
        } else {
            for (Marca m : marcas) {
                System.out.println(m);
            }
        }
    }

    @Override
    public void actualizar() {
        int id = leerEntero("Id de la marca: ");
        for (Marca m : marcas) {
            if (m.getId() == id) {
                String nuevo = leerTexto("Nuevo nombre: ");
                m.setNombre(nuevo);
                System.out.println("Actualizada: " + m);
                return;
            }
        }
        System.out.println("No se encontró marca con id " + id);
    }

    @Override
    public void eliminar() {
        int id = leerEntero("Id de la marca a eliminar: ");
        boolean eliminado = marcas.removeIf(m -> m.getId() == id);
        System.out.println(eliminado ? "Marca eliminada." : "No existía ese id.");
    }
}
