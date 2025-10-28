/**
 * Excepción personalizada para errores relacionados con el inventario.
 * <p>
 * Se utiliza para representar condiciones específicas de negocio al
 * manipular el inventario (por ejemplo, intentos inválidos de agregar o
 * eliminar productos).
 */
public class InventarioException extends Exception {
    /**
     * Construye una nueva excepción de inventario con un mensaje descriptivo.
     *
     * @param message mensaje descriptivo de la excepción
     */
    public InventarioException(String message) {
        super(message);
    }

    
}
