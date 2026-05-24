public class Principal {
    public static void main(String[] args) {
        System.out.println("=== 🏪 BIENVENIDO A LA TIENDA DE TECNOLOGÍA 🏪 ===");

        // 1. Inicializamos la caja registradora del día en cero
        double cajaDelDia = 0.0;

        // 2. Creamos dos productos en nuestra base de datos
        Producto prod1 = new Producto("PlayStation 5", 500, 2);
        //Producto prod2 = new Producto("Control DualSense", 69.99, 15);
        Cliente cliente1 = new Cliente("Ragnar",1500);
        Cliente cliente2 = new Cliente("Merlin", 100);
        Tienda miTienda = new Tienda("Cyber-Rojas Tech");



        // 3. Revisamos el inventario inicial
        prod1.consultarProsucto();
        //prod2.consultarProsucto();

        System.out.println("\n--- COMIENZAN LAS VENTAS DEL DÍA ---");

        // [TU TURNO - PASO A]:
        // Un cliente se lleva 2 PlayStation 5. Ejecuta la venta y súmala a 'cajaDelDia'.
        //cajaDelDia += prod1.vender(2);
        //System.out.println("La caja tiene: "+ cajaDelDia + " $");

        // [TU TURNO - PASO B]:
        // Otro cliente quiere comprar 30 Controles DualSense
        // Ejecuta la venta y súmala a 'cajaDelDia' (para ver cómo reacciona tu candado de stock).
        //prod2.vender(30);

        // [TU TURNO - PASO C]:
        // Un último cliente compra 3 Controles DualSense de forma exitosa. Súmalo a la caja.
        //cajaDelDia += prod2.vender(3);
        //System.out.println("La caja tiene: "+ cajaDelDia + " $");
        //cliente2.comprarProducto(prod1,1);
        //cliente1.comprarProducto(prod1,2);
        //cliente1.comprarProducto(prod1,1);

        miTienda.procesarTransaccion(cliente1,prod1,1);



        System.out.println("\n--- 🧾 CORTE DE CAJA FINAL ---");
        //4. Imprimimos cuánto dinero total recaudó la tienda
        miTienda.mostrarCierreDeCaja();
    }
}