import Model.Producto;
import View.VistaProducto;
import Controller.ProductoController;

public class Tienda {
    public static void main(String[] args) {
        VistaProducto vista = new VistaProducto();

        // Creación de productos y controladores para cada uno

        // 1. Laptop Gamer
        System.out.print("1. ");
        Producto laptop = new Producto("Laptop Gamer", 1500.00);
        ProductoController controlLaptop = new ProductoController(laptop, vista);

        controlLaptop.mostrarDetalles();
        controlLaptop.aplicarDesucentoPorcentaje(20);
        controlLaptop.aplicarDescuentoFijo(200);
        controlLaptop.aplicarSinDescuento();

        vista.mostrarSeparador();

        // 2. Camisa de Algodón
        System.out.print("2. ");
        Producto camisa = new Producto("Camisa de Algodón", 50.00);
        ProductoController controlCamisa = new ProductoController(camisa, vista);

        controlCamisa.mostrarDetalles();
        controlCamisa.aplicarDescuentoTemporada();
    }
}