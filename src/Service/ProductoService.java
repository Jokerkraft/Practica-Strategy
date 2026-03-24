package Service;

import Model.Producto;

/**
 * Interfaz que define el contrato del servicio de productos
 * Separa la lógica de negocio del controlador
 */
public interface ProductoService {
    
    /**
     * Obtiene los detalles del producto
     */
    void mostrarDetallesProducto(Producto producto);
    
    /**
     * Aplica un descuento porcentual al producto
     */
    void aplicarDescuentoPorcentaje(Producto producto, double porcentaje);
    
    /**
     * Aplica un descuento fijo al producto
     */
    void aplicarDescuentoFijo(Producto producto, double monto);
    
    /**
     * No aplica descuento al producto
     */
    void aplicarSinDescuento(Producto producto);
    
    /**
     * Aplica un descuento de temporada al producto
     */
    void aplicarDescuentoTemporada(Producto producto);
}

