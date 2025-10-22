package src.crudpoo;

import java.util.ArrayList;

public class CrudRubros extends CrudConsola<Rubro> {

    private final ArrayList<Rubro> rubros;

    public CrudRubros(ArrayList<Rubro> rubros) {
        this.rubros = rubros;
    }

    @Override
    public void crear() {
        String nombre = leerTexto("Nombre del nuevo rubro: ");
        rubros.add(new Rubro(nombre));
        System.out.println("Rubro creado.");
    }

    @Override
    public void listar() {
        if (rubros.isEmpty()) {
            System.out.println("(sin rubros)");
        } else {
            for (Rubro r : rubros) {
                System.out.println(r);
            }
        }
    }

    @Override
    public void actualizar() {
        int id = leerEntero("Id del rubro: ");
        for (Rubro r : rubros) {
            if (r.getId() == id) {
                String nuevo = leerTexto("Nuevo nombre: ");
                r.setNombre(nuevo);
                System.out.println("Actualizado: " + r);
                return;
            }
        }
        System.out.println("No se encontró rubro con id " + id);
    }

    @Override
    public void eliminar() {
        int id = leerEntero("Id del rubro a eliminar: ");
        boolean eliminado = rubros.removeIf(r -> r.getId() == id);
        System.out.println(eliminado ? "Rubro eliminado." : "No existía ese id.");
    }
}
