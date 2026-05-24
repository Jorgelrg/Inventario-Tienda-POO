

// La palabra 'extends' hace la magia de la herencia
public class ProductoDigital extends Producto {

    // Atributo único de los productos digitales
    private String linkDescarga;

    // El constructor de la hija
    public ProductoDigital(String nombreProducto, double precioProducto, String linkDescarga) {
        // 'super' invoca al constructor del padre (Producto)
        // Le pasamos el nombre, el precio y un '0' en el stock (porque es infinito)
        super(nombreProducto, precioProducto, 0);
        this.linkDescarga = linkDescarga;
    }

    // La anotación @Override le avisa a Java que vamos a rediseñar un método del padre
    @Override
    public double vender(int cantidad) {
        // Al producto digital no le importa el stock, ¡siempre hay disponibles!
        double totalCobro = this.precioProducto * cantidad;

        System.out.println("🔗 Generando enlace de descarga para " + cantidad + " unidades...");
        System.out.println("El cobro digital es de: " + totalCobro + " $");

        return totalCobro; // Devolvemos el dinero cobrado
    }
}