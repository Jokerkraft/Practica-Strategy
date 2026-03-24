package Service;

import Model.Producto;
import Estrategias.*;
import View.VistaProducto;

/**
 * Implementación del servicio de productos
 * Contiene la lógica de negocio para aplicar descuentos
 */
public class ProductoServiceImpl implements ProductoService {
    
    private VistaProducto vista;
    
    // Constructor que recibe la vista para mostrar resultados
    public ProductoServiceImpl(VistaProducto vista) {
        this.vista = vista;
    }
    
    @Override
    public void mostrarDetallesProducto(Producto producto) {
        vista.mostrarDetallesProducto(producto.getNombre(), producto.getPrecioBase());
    }
    
    @Override
    public void aplicarDescuentoPorcentaje(Producto producto, double porcentaje) {
        // Lógica de negocio: aplicar descuento porcentual
        producto.setEstrategiaDescuento(new DescuentoPorcentaje(porcentaje));
        vista.mostrarResultado("Con descuento del " + porcentaje + "%", producto.calcularPrecioFinal());
    }
    
    @Override
    public void aplicarDescuentoFijo(Producto producto, double monto) {
        // Lógica de negocio: aplicar descuento fijo
        producto.setEstrategiaDescuento(new DescuentoFijo(monto));
        vista.mostrarResultado("Con descuento fijo de $" + monto, producto.calcularPrecioFinal());
    }
    
    @Override
    public void aplicarSinDescuento(Producto producto) {
        // Lógica de negocio: no aplicar descuento
        producto.setEstrategiaDescuento(new SinDescuento());
        vista.mostrarResultado("Sin descuento", producto.calcularPrecioFinal());
    }
    
    @Override
    public void aplicarDescuentoTemporada(Producto producto) {
        // Lógica de negocio: aplicar descuento de temporada
        producto.setEstrategiaDescuento(new DescuentoTemporada());
        vista.mostrarResultado("Con descuento de temporada", producto.calcularPrecioFinal());
    }
}

