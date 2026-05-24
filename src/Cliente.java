public class Cliente {
    private String nombreCliente;
    private double saldoBilletera;

    public Cliente(String nombreCliente, double saldoBilletera){
        this.nombreCliente = nombreCliente;
        this.saldoBilletera = saldoBilletera;
    }

    public double comprarProducto(Producto prod, int cantidad) {
        double costoCompra = prod.getPrecioProducto() * cantidad;
        double dineroGastado = 0.0; // Empezamos asumiendo que no gastó nada

        if (costoCompra > saldoBilletera) {
            System.out.println("❌ Fondo insuficiente en la billetera del cliente.");
        } else {
            double dineroCobrado = prod.vender(cantidad);

            if (dineroCobrado > 0) {
                saldoBilletera -= dineroCobrado;
                dineroGastado = dineroCobrado; // ¡Guardamos el gasto real!
                System.out.println("💰 Saldo restante del cliente: $" + saldoBilletera);
            }
        }

        return dineroGastado; // Le "escupimos" a la tienda el dinero real que se gastó
    }
}
