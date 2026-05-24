public class Principal {
    public static void main(String[] args) {
        Tienda miTienda = new Tienda("Cyber-Rojas Tech");
        Cliente cliente1 = new Cliente("Ragnar", 1500.00);

        // Creamos un producto físico (pide stock y peso)
        Producto gameFisico = new ProductoFisico("Elden Ring Físico", 60.0, 5, 0.2);

        // Creamos un producto digital (pide link de descarga, no pide stock)
        Producto gameDigital = new ProductoDigital("Xbox Game Pass 1 Mes", 15.0, "https://xbox.com/redeem");

        System.out.println("=== 🛒 PROBANDO HERENCIA Y POLIMORFISMO ===");
        System.out.println("--- BIENVENIDO A LA RAMA DE DESARROLLO DE JORGE ---");

        // Compra 1: Producto Físico (Va a restar stock del padre)
        miTienda.procesarTransaccion(cliente1, gameFisico, 1);

        // Compra 2: Producto Digital (Ejecutará el @Override, ignorando el stock)
        miTienda.procesarTransaccion(cliente1, gameDigital, 1);

        // Corte final para ver que todo sumo a la misma caja
        miTienda.mostrarCierreDeCaja();
    }
}