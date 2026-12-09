package asier_adam.gestion_prestamos.model;

public class Material {

    private int id;
    private String nombre;
    private int stock;

    public Material() {
    }

    public Material(String nombre, int stock) {
        this.nombre = nombre;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "#" + id + " " + nombre + " (stock: " + stock + ")";
    }
}