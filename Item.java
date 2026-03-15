/**
 * Representa un artículo vendido en la tienda.
 * Contiene nombre y precio, y validaciones sobre el precio.
 */
public class Item {
    /**
     * Símbolo de la moneda utilizada en los precios.
     */
    public static final String MONEDA = "€";

    /**
     * Precio máximo permitido para un item.
     */
    public static final double PRECIO_MAXIMO = 5000.0;

    private String nombre;
    private double precio;

    /**
     * Crea un nuevo Item con nombre y precio.
     *
     * @param nombre nombre del producto
     * @param precio precio del producto (debe estar entre 0 y PRECIO_MAXIMO)
     * @throws IllegalArgumentException si el precio es inválido
     */
    public Item(String nombre, double precio) {
        setNombre(nombre);
        setPrecio(precio);
    }

    /**
     * Devuelve el nombre del item.
     *
     * @return nombre del item
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del item.
     *
     * @param nombre nuevo nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Devuelve el precio del item.
     *
     * @return precio del item
     */
    public double getPrecio() {
        return precio;
    }

    /**
     * Establece el precio del item.
     *
     * @param precio nuevo precio (debe estar entre 0 y PRECIO_MAXIMO)
     * @throws IllegalArgumentException si el precio es negativo o superior al máximo permitido
     */
    public void setPrecio(double precio) {
        if (precio < 0 || precio > PRECIO_MAXIMO) {
            throw new IllegalArgumentException("Precio fuera de rango: debe estar entre 0 y " + PRECIO_MAXIMO);
        }
        this.precio = precio;
    }

    /**
     * Representación legible del item, incluyendo el precio y la moneda.
     *
     * @return cadena con nombre, precio y símbolo de moneda
     */
    @Override
    public String toString() {
        return nombre + " - " + precio + " " + MONEDA;
    }
}