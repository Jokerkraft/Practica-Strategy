package Controller;

import Model.Producto;
import Estrategias.*;

// Controlador que maneja la lógica de negocio para productos
public class ProductoController {
    private Producto producto;

    // Constructor que recibe un producto para gestionar
    public ProductoController(Producto producto) {
        this.producto = producto;
    }

    // Método para aplicar descuento por porcentaje
    public double aplicarDescuentoPorcentaje(double porcentaje) {
        producto.setEstrategiaDescuento(new DescuentoPorcentaje(porcentaje));
        return producto.calcularPrecioFinal();
    }

    // Método para aplicar descuento fijo
    public double aplicarDescuentoFijo(double monto) {
        producto.setEstrategiaDescuento(new DescuentoFijo(monto));
        return producto.calcularPrecioFinal();
    }

    // Método para aplicar descuento por temporada
    public double aplicarDescuentoTemporada() {
        producto.setEstrategiaDescuento(new DescuentoTemporada());
        return producto.calcularPrecioFinal();
    }

    // Método para obtener el precio sin descuento
    public double obtenerPrecioSinDescuento() {
        producto.setEstrategiaDescuento(new SinDescuento());
        return producto.calcularPrecioFinal();
    }

    // Getters
    public String getNombreProducto() {
        return producto.getNombre();
    }

    public double getPrecioBase() {
        return producto.getPrecioBase();
    }

    public Producto getProducto() {
        return producto;
    }
}
