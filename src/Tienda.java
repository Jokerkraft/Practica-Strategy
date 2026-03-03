import Model.Producto;
import Controller.ProductoController;
import View.VistaProducto;

// Clase principal que implementa la arquitectura MVC
public class Tienda {
    public static void main(String[] args) {
        // Crear productos (Model)
        Producto laptop = new Producto("Laptop Gamer", 1500.00);
        Producto camisa = new Producto("Camisa de Algodón", 50.00);

        // Crear controladores para gestionar los productos (Controller)
        ProductoController controladorLaptop = new ProductoController(laptop);
        ProductoController controladorCamisa = new ProductoController(camisa);

        // Crear vista para mostrar información (View)
        VistaProducto vista = new VistaProducto();

        // Mostrar información del primer producto
        System.out.println("1. Producto: " + controladorLaptop.getNombreProducto());
        vista.mostrarProducto(controladorLaptop);
        vista.mostrarPrecioConDescuentoPorcentaje(controladorLaptop, 20);
        vista.mostrarPrecioConDescuentoFijo(controladorLaptop, 200);
        vista.mostrarPrecioSinDescuento(controladorLaptop);

        vista.mostrarSeparador();

        // Mostrar información del segundo producto
        System.out.println("2. Producto: " + controladorCamisa.getNombreProducto());
        vista.mostrarProducto(controladorCamisa);
        vista.mostrarPrecioConDescuentoTemporada(controladorCamisa);
    }
}