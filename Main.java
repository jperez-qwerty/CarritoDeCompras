/**
 * Clase de prueba para CarritoDeCompras e Item.
 * Añade items con cantidades y prueba manejo de excepciones.
 */
public class Main {
    /**
     * Punto de entrada de la aplicación de prueba.
     *
     * @param args argumentos de línea de comandos (no usados)
     */
    public static void main(String[] args) {
        CarritoDeCompras carrito = new CarritoDeCompras();

        Item camiseta = new Item("Camiseta", 20.99);
        Item pantalones = new Item("Pantalones", 34.99);

        // Añadir items con cantidades
        carrito.agregarItem(camiseta, 2);
        carrito.agregarItem(pantalones, 1);

        // Intentar añadir una cantidad inválida para provocar la excepción y capturarla
        try {
            carrito.agregarItem(camiseta, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción esperada al añadir cantidad inválida: " + e.getMessage());
        }

        // Imprimir detalle actual
        carrito.imprimirDetalle();

        // Probar remover un item que no existe (demostración de excepción)
        Item calcetines = new Item("Calcetines", 5.0);
        try {
            carrito.removerItem(calcetines);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción esperada al remover item inexistente: " + e.getMessage());
        }
    }
}