package View;

import Controller.ProductoController;

// Vista que presenta la información de los productos al usuario
public class VistaProducto {

    // Método para mostrar la información completa de un producto
    public void mostrarProducto(ProductoController controlador) {
        System.out.println("Producto: " + controlador.getNombreProducto());
        System.out.println("Precio base: $" + controlador.getPrecioBase());
    }

    // Método para mostrar el precio con descuento por porcentaje
    public void mostrarPrecioConDescuentoPorcentaje(ProductoController controlador, double porcentaje) {
        double precioFinal = controlador.aplicarDescuentoPorcentaje(porcentaje);
        System.out.println("   Con descuento del " + porcentaje + "%: $" + precioFinal);
    }

    // Método para mostrar el precio con descuento fijo
    public void mostrarPrecioConDescuentoFijo(ProductoController controlador, double monto) {
        double precioFinal = controlador.aplicarDescuentoFijo(monto);
        System.out.println("   Con descuento fijo de $" + monto + ": $" + precioFinal);
    }

    // Método para mostrar el precio con descuento de temporada
    public void mostrarPrecioConDescuentoTemporada(ProductoController controlador) {
        double precioFinal = controlador.aplicarDescuentoTemporada();
        System.out.println("   Con descuento de temporada: $" + precioFinal);
    }

    // Método para mostrar el precio sin descuento
    public void mostrarPrecioSinDescuento(ProductoController controlador) {
        double precioFinal = controlador.obtenerPrecioSinDescuento();
        System.out.println("   Sin descuento: $" + precioFinal);
    }

    // Método para mostrar un separador entre productos
    public void mostrarSeparador() {
        System.out.println("--------------------------------------------------");
    }
}
