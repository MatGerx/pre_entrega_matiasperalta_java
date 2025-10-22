package src.crudpoo;

import java.util.ArrayList;

public class CrudProductos extends CrudConsola<Producto> {

    private final ArrayList<Producto> productos;
    private final ArrayList<Rubro> rubros;
    private final ArrayList<Marca> marcas;
    private final ArrayList<Proveedor> proveedores;

    public CrudProductos(ArrayList<Producto> productos,
            ArrayList<Rubro> rubros,
            ArrayList<Marca> marcas,
            ArrayList<Proveedor> proveedores) {
        this.productos = productos;
        this.rubros = rubros;
        this.marcas = marcas;
        this.proveedores = proveedores;
    }

    @Override
    public void crear() {
        System.out.println("1) Crear Artículo");
        System.out.println("2) Crear Servicio");
        int op = leerEntero("Elegí una opción: ");

        if (op == 1) {
            String nombre = leerTexto("Nombre: ");
            double precio = leerDouble("Precio: ");

            if (rubros.isEmpty()) {
                System.out.println("No hay rubros. Creá uno primero.");
                return;
            }
            if (marcas.isEmpty()) {
                System.out.println("No hay marcas. Creá una primero.");
                return;
            }
            if (proveedores.isEmpty()) {
                System.out.println("No hay proveedores. Creá uno primero.");
                return;
            }

            // tengo la opcion de elegir el rubro
            System.out.println("Rubros:");
            for (Rubro r : rubros)
                System.out.println(r.getId() + ") " + r.getNombre());
            int idRub = leerEntero("Elegí id de rubro: ");
            Rubro rubSel = null;
            for (Rubro r : rubros)
                if (r.getId() == idRub) {
                    rubSel = r;
                    break;
                }

            // tengo la opcion de elegir la marca
            System.out.println("Marcas:");
            for (Marca m : marcas)
                System.out.println(m.getId() + ") " + m.getNombre());
            int idMar = leerEntero("Elegí id de marca: ");
            Marca marSel = null;
            for (Marca m : marcas)
                if (m.getId() == idMar) {
                    marSel = m;
                    break;
                }

            // tengo la opcion de elegir el proovedor
            System.out.println("Proveedores:");
            for (Proveedor p : proveedores)
                System.out.println(p.getId() + ") " + p.getNombre());
            int idProv = leerEntero("Elegí id de proveedor: ");
            Proveedor provSel = null;
            for (Proveedor p : proveedores)
                if (p.getId() == idProv) {
                    provSel = p;
                    break;
                }

            if (rubSel != null && marSel != null && provSel != null) {
                productos.add(new Articulo(nombre, precio, rubSel, marSel, provSel));
                System.out.println("Artículo creado.");
            } else {
                System.out.println("Datos inválidos (rubro/marca/proveedor).");
            }

        } else if (op == 2) {
            String nombre = leerTexto("Nombre: ");
            double precio = leerDouble("Precio: ");
            int duracion = leerEntero("Duración (horas): ");
            productos.add(new Servicio(nombre, precio, duracion));
            System.out.println("Servicio creado.");
        } else {
            System.out.println("Opción inválida.");
        }
    }

    @Override
    public void listar() {
        if (productos.isEmpty()) {
            System.out.println("(sin productos)");
        } else {
            for (Producto p : productos)
                System.out.println(p);
        }
    }

    @Override
    public void actualizar() {
        int id = leerEntero("Id del producto: ");
        for (Producto p : productos) {
            if (p.getId() == id) {
                String nuevoNombre = leerTexto("Nuevo nombre: ");
                double nuevoPrecio = leerDouble("Nuevo precio: ");
                p.setNombre(nuevoNombre);
                p.setPrecio(nuevoPrecio);

                if (p instanceof Articulo a) {
                    // Si quiero cambiar el rubro
                    System.out.println("¿Cambiar rubro? 1=Sí / 0=No");
                    if (leerEntero("Opción: ") == 1) {
                        for (Rubro r : rubros)
                            System.out.println(r.getId() + ") " + r.getNombre());
                        int idRub = leerEntero("Elegí id de rubro: ");
                        for (Rubro r : rubros)
                            if (r.getId() == idRub) {
                                a.setRubro(r);
                                break;
                            }
                    }
                    // Si quiero cambiar la marca
                    System.out.println("¿Cambiar marca? 1=Sí / 0=No");
                    if (leerEntero("Opción: ") == 1) {
                        for (Marca m : marcas)
                            System.out.println(m.getId() + ") " + m.getNombre());
                        int idMar = leerEntero("Elegí id de marca: ");
                        for (Marca m : marcas)
                            if (m.getId() == idMar) {
                                a.setMarca(m);
                                break;
                            }
                    }
                    // Si quiero cambiar el proovedor
                    System.out.println("¿Cambiar proveedor? 1=Sí / 0=No");
                    if (leerEntero("Opción: ") == 1) {
                        for (Proveedor pr : proveedores)
                            System.out.println(pr.getId() + ") " + pr.getNombre());
                        int idProv = leerEntero("Elegí id de proveedor: ");
                        for (Proveedor pr : proveedores)
                            if (pr.getId() == idProv) {
                                a.setProveedor(pr);
                                break;
                            }
                    }
                }

                if (p instanceof Servicio s) {
                    System.out.println("¿Cambiar duración (horas)? 1=Sí / 0=No");
                    if (leerEntero("Opción: ") == 1) {
                        int dur = leerEntero("Nueva duración (horas): ");
                        s.setDuracionHoras(dur);
                    }
                }

                System.out.println("Actualizado: " + p);
                return;
            }
        }
        System.out.println("No se encontró producto con id " + id);
    }

    @Override
    public void eliminar() {
        int id = leerEntero("Id del producto a eliminar: ");
        boolean eliminado = productos.removeIf(p -> p.getId() == id);
        System.out.println(eliminado ? "Producto eliminado." : "No existía ese id.");
    }
}
