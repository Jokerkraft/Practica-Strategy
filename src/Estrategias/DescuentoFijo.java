package Estrategias;

// Implementación de la estrategia de descuento fijo
public class DescuentoFijo implements DescuentoStrategy {
    private double montoDescuento;

    // Constructor que establece el monto fijo de descuento
    public DescuentoFijo(double montoDescuento) {
        this.montoDescuento = montoDescuento;
    }

    // Método que aplica el descuento fijo al precio original para asegurar que el precio final no sea negativo
    @Override
    public double aplicarDescuento(double precioOriginal) {
        return Math.max(0, precioOriginal - montoDescuento);
    }
}

