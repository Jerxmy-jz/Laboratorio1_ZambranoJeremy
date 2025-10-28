/**
 * Producto especializado para artículos alimenticios.
 * <p>
 * Añade el campo de fecha de caducidad al comportamiento común de
 * {@link Producto}.
 */
public class ProductoAlimenticio extends Producto {
    private String fechaCaducidad;

    /**
     * Crea un nuevo producto alimenticio.
     *
     * @param codigo          código identificador del producto
     * @param nombre          nombre del producto
     * @param precio          precio del producto
     * @param fechaCaducidad  fecha de caducidad en formato YYYY-MM-DD
     * @throws InventarioException si la fecha de caducidad es una fecha pasada
     */
    public ProductoAlimenticio(String codigo, String nombre, double precio, String fechaCaducidad) throws InventarioException {
        super(codigo, nombre, precio, getContadorProductos());
        setFechaCaducidad(fechaCaducidad);  // Reutilizamos la validación del setter
    }

    /**
     * Obtiene la fecha de caducidad del producto.
     *
     * @return la fecha de caducidad en formato texto
     */
    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    /**
     * Establece la fecha de caducidad del producto.
     *
     * @param fechaCaducidad nueva fecha de caducidad en formato YYYY-MM-DD
     * @throws InventarioException si la fecha proporcionada es pasada o no tiene el formato correcto
     */
    public void setFechaCaducidad(String fechaCaducidad) throws InventarioException {
        // Validar el formato YYYY-MM-DD
        if (!fechaCaducidad.matches("\\d{4}-\\d{2}-\\d{2}")) {
            throw new InventarioException("La fecha debe tener el formato YYYY-MM-DD");
        }

        // Separar la fecha en año, mes y día
        String[] partes = fechaCaducidad.split("-");
        int anio = Integer.parseInt(partes[0]);
        int mes = Integer.parseInt(partes[1]);
        int dia = Integer.parseInt(partes[2]);
        
        // Obtener fecha actual
        java.util.Calendar hoy = java.util.Calendar.getInstance();
        int anioActual = hoy.get(java.util.Calendar.YEAR);
        int mesActual = hoy.get(java.util.Calendar.MONTH) + 1; // Calendar usa 0-11 para meses
        int diaActual = hoy.get(java.util.Calendar.DAY_OF_MONTH);
        
        // Comparar fechas
        if (anio < anioActual || 
            (anio == anioActual && mes < mesActual) ||
            (anio == anioActual && mes == mesActual && dia < diaActual)) {
            throw new InventarioException("El producto está caducado.");
        }
        
        this.fechaCaducidad = fechaCaducidad;
    }

    @Override
    protected String getDetalleBase() {
        return super.getDetalleBase() + ", Fecha de Caducidad: " + getFechaCaducidad();
    }
    
}
