package Model;

import Estrategias.DescuentoStrategy;
import Estrategias.SinDescuento;

// Clase Producto que utiliza la estrategia de descuento
public class Producto {
    private String nombre, producto;
    private double precioBase;
    private DescuentoStrategy estrategiaDescuento;

    // Constructor que inicializa el producto con un nombre, precio base y una estrategia de descuento por defecto
    public Producto(String nombre, double precioBase) {
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.estrategiaDescuento = new SinDescuento(); // Estrategia por defecto
    }

    // Método para establecer la estrategia de descuento que se desea aplicar al producto
    public void setEstrategiaDescuento(DescuentoStrategy estrategiaDescuento) {
        this.estrategiaDescuento = estrategiaDescuento;
    }

    //  Método que calcula el precio final del producto aplicando la estrategia de descuento seleccionada
    public double calcularPrecioFinal() {
        return estrategiaDescuento.aplicarDescuento(precioBase);
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public double getPrecioBase() {
        return precioBase;
    }
}