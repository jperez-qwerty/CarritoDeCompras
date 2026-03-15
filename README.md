# Carrito de Compras — Refactorización (Clean Code)

Breve introducción
Este proyecto contiene una versión refactorizada de una simple aplicación de carrito de compras en Java. El objetivo ha sido aplicar principios de Clean Code y buenas prácticas de diseño para mejorar legibilidad, mantenibilidad y escalabilidad sin cambiar la lógica de negocio.

Principios y cambios aplicados
- Separación de responsabilidades
  - Clases separadas por responsabilidad: Item (modelo), CarritoDeCompras (lógica de negocio) y Main (punto de entrada y pruebas).
- Encapsulamiento
  - Atributos privados en Item con getters/setters públicos para controlar el acceso y validar datos.
- Constantes explícitas
  - Uso de constants public static final para MONEDA, PRECIO_MAXIMO y CABECERA, mejorando claridad y evitando valores mágicos.
- Validación y robustez
  - Validaciones en constructor y setPrecio de Item para asegurar precios válidos; lanzamiento de IllegalArgumentException cuando corresponde.
  - Validación en CarritoDeCompras.agregarItem para evitar cantidades no válidas; CarritoDeCompras.removerItem lanza excepción si el item no existe.
- Escalabilidad y estructura de datos adecuada
  - Uso de Map<Item, Integer> (HashMap) en lugar de una lista simple: permite almacenar cantidades por item y realizar operaciones de agregación eficientemente.
  - Método agregarItem usa items.merge(...) para sumar cantidades cuando el item ya existe.
- Separación de lógica de presentación y cálculo
  - Método calcularTotal() independiente que acumula precio * cantidad.
  - imprimirDetalle() utiliza la constante CABECERA, itera el Map mostrando cada entrada y finalmente imprime el total usando calcularTotal().
- Documentación
  - Javadoc añadidos a las tres clases y a los métodos públicos para facilitar su comprensión y uso.
- Manejo de errores demostrable
  - Main contiene ejemplos que agregan items con cantidades y capturan excepciones esperadas (cantidad inválida, intento de remover item inexistente).

Cómo compilar y ejecutar (Windows)
1. Compilar:
   javac *.java
2. Ejecutar:
   java Main

Resultado esperado
- Impresión del detalle del carrito con cantidades, descripción de cada item y total en la moneda definida.
- Mensajes de excepción impresos cuando se prueban condiciones inválidas (ej.: agregar cantidad 0, remover item inexistente).

Notas finales
Los cambios priorizan claridad, responsabilidad única y facilidad para futuras extensiones (por ejemplo, añadir descuentos, persistencia o pruebas unitarias). Para seguir mejorando: considerar pruebas unitarias, equals/hashCode en Item (para uso seguro como clave en Map) y hacer Item inmutable si procede.