public class Tienda {
    private String nombreTienda;
    private double caja;

    public Tienda(String nombreTienda) {
        this.nombreTienda = nombreTienda;
        this.caja = 0.0;
    }

    public void procesarTransaccion(Cliente cliente, Producto producto, int cantidad) {
        System.out.println("\n[CAJA] " + nombreTienda + " procesando orden de " + cantidad + " unidades...");

        // Mandamos al cliente a comprar el producto y lo que gaste, lo sumamos DIRECTO a la caja
        double pagoRecibido = cliente.comprarProducto(producto, cantidad);

        caja += pagoRecibido; // La caja de la tienda se actualiza con dinero real
    }

    // El método de cierre que nos faltaba
    public void mostrarCierreDeCaja() {
        System.out.println("\n=== 🧾 CORTE DE CAJA FINAL: " + nombreTienda + " ===");
        System.out.println("Dinero total acumulado en caja: $" + caja);
    }
}