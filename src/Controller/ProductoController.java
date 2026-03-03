package Controller;

import Model.Producto;
import Estrategias.*;
import View.VistaProducto;

// Controlador que maneja la lógica de negocio para productos
public class ProductoController {
    private Producto modelo;
    private VistaProducto vista;

    // Constructor que recibe un producto para gestionar
    public ProductoController(Producto modelo, VistaProducto vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    // Metodo para mostrar la informacion del producto
    public void mostrarDetalles() {
        vista.mostrarDetallesProducto(modelo.getNombre(), modelo.getPrecioBase());
    }

    // Metodo para aplicar un descuento porcenual al producto y mostrar el resultado
    public void aplicarDesucentoPorcentaje(double porcentaje) {
        modelo.setEstrategiaDescuento((new DescuentoPorcentaje(porcentaje)));
        vista.mostrarResultado("Con descuento del " + porcentaje + "%", modelo.calcularPrecioFinal());
    }

    // Metodo para aplicar un descuento fijo al prodcuto y mostrar el resultado
    public void aplicarDescuentoFijo(double monto) {
        modelo.setEstrategiaDescuento(new DescuentoFijo(monto));
        vista.mostrarResultado("Con descuento fijo de $" + monto, modelo.calcularPrecioFinal());
    }

    // Metodo para no aplicar ningun descuento al producto y mostrar el resultado
    public void aplicarSinDescuento() {
        modelo.setEstrategiaDescuento(new SinDescuento());
        vista.mostrarResultado("Sin descuento", modelo.calcularPrecioFinal());
    }

    // Meotodo para aplicar un descuento de temporada al producto y mostrarlo
    public void aplicarDescuentoTemporada() {
        modelo.setEstrategiaDescuento(new DescuentoTemporada());
        vista.mostrarResultado("Con descuento de temporada", modelo.calcularPrecioFinal());
    }
}
