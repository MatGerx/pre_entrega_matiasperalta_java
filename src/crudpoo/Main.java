package src.crudpoo;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        final ArrayList<Producto> productos = new ArrayList<>();
        final ArrayList<Rubro> rubros = new ArrayList<>();
        final ArrayList<Marca> marcas = new ArrayList<>();
        final ArrayList<Proveedor> proveedores = new ArrayList<>();

        rubros.add(new Rubro("Tecnología"));
        rubros.add(new Rubro("Hogar"));
        rubros.add(new Rubro("Libros"));

        marcas.add(new Marca("Genérica"));
        marcas.add(new Marca("Premium"));

        proveedores.add(new Proveedor("Distribuidora Sur", "11-5555-5555"));
        proveedores.add(new Proveedor("Mayorista Norte", "ventas@norte.com"));

        final CrudRubros crudRub = new CrudRubros(rubros);
        final CrudMarcas crudMar = new CrudMarcas(marcas);
        final CrudProveedores crudProv = new CrudProveedores(proveedores);
        final CrudProductos crudProd = new CrudProductos(productos, rubros, marcas, proveedores);

        int opcion;
        do {
            System.out.println("\n=== Menú Principal ===");
            System.out.println("1) CRUD de Productos");
            System.out.println("2) CRUD de Rubros");
            System.out.println("3) CRUD de Proveedores");
            System.out.println("4) CRUD de Marcas");
            System.out.println("0) Salir");
            System.out.print("Opción: ");
            String linea = crudProd.scanner.nextLine();
            try {
                opcion = Integer.parseInt(linea.trim());
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1 -> {
                    int op;
                    do {
                        crudProd.mostrarOpciones();
                        op = crudProd.leerEntero("");
                        switch (op) {
                            case 1 -> crudProd.crear();
                            case 2 -> crudProd.listar();
                            case 3 -> crudProd.actualizar();
                            case 4 -> crudProd.eliminar();
                            case 0 -> System.out.println("Volviendo al menú principal...");
                            default -> System.out.println("Opción inválida");
                        }
                    } while (op != 0);
                }
                case 2 -> {
                    int op;
                    do {
                        crudRub.mostrarOpciones();
                        op = crudRub.leerEntero("");
                        switch (op) {
                            case 1 -> crudRub.crear();
                            case 2 -> crudRub.listar();
                            case 3 -> crudRub.actualizar();
                            case 4 -> crudRub.eliminar();
                            case 0 -> System.out.println("Volviendo al menú principal...");
                            default -> System.out.println("Opción inválida");
                        }
                    } while (op != 0);
                }
                case 3 -> {
                    int op;
                    do {
                        crudProv.mostrarOpciones();
                        op = crudProv.leerEntero("");
                        switch (op) {
                            case 1 -> crudProv.crear();
                            case 2 -> crudProv.listar();
                            case 3 -> crudProv.actualizar();
                            case 4 -> crudProv.eliminar();
                            case 0 -> System.out.println("Volviendo al menú principal...");
                            default -> System.out.println("Opción inválida");
                        }
                    } while (op != 0);
                }
                case 4 -> {
                    int op;
                    do {
                        crudMar.mostrarOpciones();
                        op = crudMar.leerEntero("");
                        switch (op) {
                            case 1 -> crudMar.crear();
                            case 2 -> crudMar.listar();
                            case 3 -> crudMar.actualizar();
                            case 4 -> crudMar.eliminar();
                            case 0 -> System.out.println("Volviendo al menú principal...");
                            default -> System.out.println("Opción inválida");
                        }
                    } while (op != 0);
                }
                case 0 -> System.out.println("¡Hasta luego!");
                default -> System.out.println("Opción inválida");
            }
        } while (opcion != 0);
    }
}
