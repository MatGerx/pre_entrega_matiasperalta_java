package src.crudpoo;

public class Articulo extends Producto {

    private Rubro rubro;
    private Marca marca;
    private Proveedor proveedor;

    public Articulo(String nombre, double precio, Rubro rubro) {
        super(nombre, precio);
        this.rubro = rubro;
    }

    public Articulo(String nombre, double precio, Rubro rubro, Marca marca, Proveedor proveedor) {
        super(nombre, precio);
        this.rubro = rubro;
        this.marca = marca;
        this.proveedor = proveedor;
    }

    public Rubro getRubro() {
        return rubro;
    }

    public void setRubro(Rubro rubro) {
        this.rubro = rubro;
    }

    public Marca getMarca() {
        return marca;
    }

    public void setMarca(Marca marca) {
        this.marca = marca;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    @Override
    public double calcularDescuento() {
        return getPrecio() * 0.90;
    }

    @Override
    public String toString() {
        String nRubro = (rubro != null ? rubro.getNombre() : "Sin rubro");
        String nMarca = (marca != null ? marca.getNombre() : "Sin marca");
        String nProv = (proveedor != null ? proveedor.getNombre() : "Sin proveedor");
        return super.toString() + " [rubro=" + nRubro + ", marca=" + nMarca + ", proveedor=" + nProv + "]";
    }
}
