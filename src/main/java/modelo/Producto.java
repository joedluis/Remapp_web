package modelo;

public class Producto {

    private int id_producto;
    private String nombre;
    private double precio;
    private int stock;
    private String id_categoria;


    public Producto() {
    }

    public Producto(int id_producto, String nombre, double precio, int stock, String id_categoria){
        this.id_producto=id_producto;
        this.nombre=nombre;
        this.precio=precio;
        this.stock=stock;
        this.id_categoria=id_categoria;
    }

    public int getIdProducto() {
        return id_producto;
    }

    public void setIdProducto(int id) {
        this.id_producto = id;
    }

    public String getNombre() { return nombre;}

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getIdCategoria() { return id_categoria; }

    public void setIdCategoria(String id_categoria) {
        this.id_categoria = id_categoria;
    }
}



