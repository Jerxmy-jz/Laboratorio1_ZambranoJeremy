/**
 * Representa un producto electrónico.
 * <p>
 * Actualmente esta clase es un marcador y puede ampliarse con atributos
 * específicos de productos electrónicos como garantía, voltaje, fabricante, etc.
 */
public class ProductoElectronico extends Producto {
    /**
     * Crea un nuevo producto electrónico.
     *
     * @param codigo  código identificador del producto
     * @param nombre  nombre del producto
     * @param precio  precio del producto
     */
    private int mesesGarantia;

    public ProductoElectronico(String codigo, String nombre, double precio, int mesesGarantia) {
        super(codigo, nombre, precio, getContadorProductos());
        this.mesesGarantia = mesesGarantia;
    }

    public int getMesesGarantia() {
        return mesesGarantia;
    }

    public void setMesesGarantia(int mesesGarantia) {
        if(mesesGarantia < 0){
            throw new IllegalArgumentException("Los meses de garantía no pueden ser negativos.");
        }else{
            this.mesesGarantia = mesesGarantia;
        }
    }
    
    @Override
    protected String getDetalleBase() {
        return super.getDetalleBase() + ", Tipo: Electrónico, Meses de Garantía: " + mesesGarantia  ;
    }
    
}
