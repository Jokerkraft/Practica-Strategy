package Estrategias;

// Clase concreta que implementa la estrategia de descuento por temporada
public class DescuentoTemporada implements DescuentoStrategy {
    private double porcentajeBase;

    // Constructor que establece un porcentaje base para el descuento de temporada
    public DescuentoTemporada() {
        this.porcentajeBase = 15.0;
    }

    // Método que aplica el descuento de temporada al precio original
    @Override
    public double aplicarDescuento(double precioOriginal) {
        double descuento = precioOriginal * (porcentajeBase / 100);
        return precioOriginal - descuento;
    }
}

