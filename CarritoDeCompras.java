import java.util.HashMap;
import java.util.Map;

/**
 * Carrito de compras que almacena items y sus cantidades.
 * Responsable de agregar, remover, imprimir y calcular el total.
 */
public class CarritoDeCompras {
    /**
     * Texto de cabecera para el ticket/imprimirDetalle.
     */
    public static final String CABECERA = "Detalles del carrito de compras:";

    private Map<Item, Integer> items;

    /**
     * Crea un carrito vacío.
     */
    public CarritoDeCompras() {
        this.items = new HashMap<>();
    }

    /**
     * Agrega una cantidad de un item al carrito. Si el item ya existe, suma la cantidad.
     *
     * @param item     item a agregar
     * @param cantidad cantidad a agregar (debe ser > 0)
     * @throws IllegalArgumentException si la cantidad es menor o igual a 0
     */
    public void agregarItem(Item item, int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que 0");
        }
        items.merge(item, cantidad, Integer::sum);
    }

    /**
     * Remueve un item del carrito.
     *
     * @param item item a remover
     * @throws IllegalArgumentException si el item no existe en el carrito
     */
    public void removerItem(Item item) {
        if (!items.containsKey(item)) {
            throw new IllegalArgumentException("El item no existe en el carrito");
        }
        items.remove(item);
    }

    /**
     * Calcula el total del carrito multiplicando precio * cantidad para cada item.
     *
     * @return total acumulado
     */
    public double calcularTotal() {
        double total = 0;
        for (Map.Entry<Item, Integer> entry : items.entrySet()) {
            Item item = entry.getKey();
            int cantidad = entry.getValue();
            total += item.getPrecio() * cantidad;
        }
        return total;
    }

    /**
     * Imprime el detalle del carrito: cabecera, cada línea con cantidad y item,
     * y el total final.
     */
    public void imprimirDetalle() {
        System.out.println(CABECERA);
        for (Map.Entry<Item, Integer> entry : items.entrySet()) {
            Item item = entry.getKey();
            int cantidad = entry.getValue();
            System.out.println(cantidad + " x " + item.toString());
        }
        System.out.println("Total: " + Item.MONEDA + calcularTotal());
    }
}

class Item {
    public static final String MONEDA = "€";
    private String nombre;
    private double precio;

    public Item(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    @Override
    public String toString() {
        return nombre + " - " + precio + " " + MONEDA;
    }
}