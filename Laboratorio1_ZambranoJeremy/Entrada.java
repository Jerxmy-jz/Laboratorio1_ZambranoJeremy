/**
 * Entrada principal para la aplicación de ejemplo.
 * <p>
 * Contiene el método {@code main} utilizado como punto de inicio al ejecutar
 * la aplicación desde la línea de comandos.
 */
import java.util.Scanner;

public class Entrada {
   public static void main(String[] args) {
        Scanner scanner = null;
        try {
            scanner = new Scanner(System.in);
            System.out.println("Bienvenido al sistema de inventario.");
            
            // Leer código
            System.out.println("Ingrese el código del producto:");
            String codigo = scanner.nextLine();
            
            // Leer nombre
            System.out.println("Ingrese el nombre del producto:");
            String nombre = scanner.nextLine();
            
            // Leer precio
            System.out.println("Ingrese el precio del producto:");
            double precio = scanner.nextDouble();
            scanner.nextLine();  // Limpiar el buffer
            
            // Leer fecha de caducidad
            System.out.println("Ingrese la fecha de caducidad (YYYY-MM-DD):");
            String fechaCaducidad = scanner.nextLine();

            // Crear el producto y mostrar sus detalles
            ProductoAlimenticio producto = new ProductoAlimenticio(codigo, nombre, precio, fechaCaducidad);
            System.out.println("\nDetalles del producto creado:");
            System.out.println("Código: " + producto.getCodigo());
            System.out.println("Nombre: " + producto.getNombre());
            System.out.println("Precio: " + producto.getPrecio());
            System.out.println("Fecha de caducidad: " + producto.getFechaCaducidad());
            
        } catch (InventarioException e) {
            System.out.println("Error de negocio: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error de validación: " + e.getMessage());
        } catch (java.util.InputMismatchException e) {
            System.out.println("Error de entrada: Por favor, ingrese el tipo de dato correcto");
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        } finally {
            if (scanner != null) {
                scanner.close();
            }
        }
        
        // Mostrar el contador total de productos
        System.out.println("\nTotal de productos creados: " + Producto.getContadorProductos());
    }
}
