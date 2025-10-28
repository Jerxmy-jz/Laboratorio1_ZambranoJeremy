/**
 * Representa un producto genérico en el inventario.
 * <p>
 * Mantiene información básica común a todos los tipos de productos: código,
 * nombre y precio. También lleva un contador estático de productos creados.
 */
public abstract class Producto {
    private String codigo;
    private String nombre;
    private double precio;
    private static int contadorProductos = 0;

    /**
     * Crea una nueva instancia de Producto.
     *
     * @param codigo             código identificador del producto
     * @param nombre             nombre descriptivo del producto
     * @param precio             precio del producto
     * @param contadorProductos  (no se usa) valor para el contador de productos
     * @throws IllegalArgumentException si el precio es negativo o el nombre está vacío
     */
    public Producto(String codigo, String nombre, double precio, int contadorProductos) {
        setCodigo(codigo);
        setNombre(nombre);  // esto validará que nombre no sea null/vacío
        setPrecio(precio);  // esto validará que precio no sea negativo
        Producto.contadorProductos++;  // usar acceso estático como sugiere el compilador
    }

    /**
     * Obtiene el código del producto.
     *
     * @return el código único del producto
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     * Obtiene el nombre del producto.
     *
     * @return el nombre descriptivo del producto
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene el precio del producto.
     *
     * @return el precio actual del producto
     */
    public double getPrecio() {
        return precio;
    }

    /**
     * Establece el precio del producto.
     *
     * @param precio el nuevo precio a asignar
     * @throws IllegalArgumentException si el precio es negativo
     */
    public void setPrecio(double precio) {
        if(precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        this.precio = precio;
    }
     
    /**
     * Modifica el código identificador del producto.
     *
     * @param codigo nuevo código para el producto
     */
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    /**
     * Modifica el nombre del producto.
     *
     * @param nombre nuevo nombre del producto; no puede ser nulo ni vacío
     * @throws IllegalArgumentException si {@code nombre} es nulo o vacío
     */
    public void setNombre(String nombre) {
        if(nombre == null || nombre.isEmpty()){
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }else{
            this.nombre = nombre;
        }
    }


    /**
     * Obtiene el número total de productos creados (contador estático).
     *
     * @return cantidad de productos creados
     */
    public static int getContadorProductos() {
        return contadorProductos;
    }

    protected  String getDetalleBase() {
        return "Código: " +  getCodigo() + ", Nombre: " + getNombre() + ", Precio: " + getPrecio();
    }
   



}
