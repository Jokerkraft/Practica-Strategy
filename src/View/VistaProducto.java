package View;

import Controller.ProductoController;

// Vista que presenta la información de los productos al usuario
public class VistaProducto {

    // Método para mostrar la información completa de un producto
    public void mostrarDetallesProducto(String nombre, double precioBase){
        System.out.println("Producto: " + nombre);
        System.out.println("Precio base: $" + precioBase);
    }

    // Metodo para mostrar el resultado del producto
    public void mostrarResultado(String mensaje, double precioFinal){
        System.out.println(" " + mensaje + ": $" + precioFinal);
    }
    // Separador para los espacios entre los productos
    public void mostrarSeparador(){
        System.out.println("------------------------------------------------------");
    }
}
