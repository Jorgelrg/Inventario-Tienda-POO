
//Creamos la clase Producto
public class Producto {

    //Creamos los atributos
    protected String nombreProducto;
    protected double precioProducto;
    protected int stock;

    //Creamos el constructor
    public Producto(String nombreProducto, double precioProducto, int stock){
        this.nombreProducto = nombreProducto;
        this.precioProducto = precioProducto;
        this. stock = stock;
    }

    //Creamos los metodos
    public void consultarProsucto(){
        System.out.println("Nombre del producto: " + nombreProducto);
        System.out.println("Precio: " + precioProducto);
        System.out.println("Stock: " + stock);
    }

    public double vender(int cantidad) {
        double ganancia = 0;
        if (stock < cantidad) {
            System.out.println("No hay stock suficciente para la venta");
        } else {
            ganancia = cantidad * precioProducto;
            System.out.println("La venta es de: " + ganancia + " $");
            System.out.println("El stock anterior era: " + stock);
            stock -= cantidad;
            System.out.println("El stock actual es de: " + stock);

        }

        return ganancia;
    }

    public void reabastecer(int cantidad){
        System.out.println("El stock anterior era: " + stock);
        stock += cantidad;
        System.out.println("El stock actual es de: " + stock);
    }

    // Agrega esto en tu clase Producto si no lo tenías para poder leer el precio desde fuera:
    public double getPrecioProducto() {
        return precioProducto;
    }
}

