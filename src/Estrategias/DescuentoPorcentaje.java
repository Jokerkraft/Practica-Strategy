package Estrategias;

// Clase que implementa la estrategia de descuento por porcentaje
public class DescuentoPorcentaje implements DescuentoStrategy {
    private double porcentaje;

    // Constructor que establece el porcentaje de descuento
    public DescuentoPorcentaje(double porcentaje) {
        this.porcentaje = porcentaje;
    }

    // Método que aplica el descuento por porcentaje al precio original
    @Override
    public double aplicarDescuento(double precioOriginal) {
        double descuento = precioOriginal * (porcentaje / 100);
        return precioOriginal - descuento;
    }
}

