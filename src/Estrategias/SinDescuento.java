package Estrategias;

// Estrategia concreta que no aplica ningún descuento
public class SinDescuento implements DescuentoStrategy {

    // Método que devuelve el precio original sin aplicar ningún descuento
    @Override
    public double aplicarDescuento(double precioOriginal) {
        return precioOriginal;
    }
}

