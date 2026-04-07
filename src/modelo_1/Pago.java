package modelo_1;

public class Pago {
    private String codigo;
    private double pagoHabitacion;
    private double pagoInicial;
    private double consumoAdicional;

    public Pago(String codigoReserva, double pagoHabitacion) {
        this.codigo = codigoReserva;
        this.pagoHabitacion = pagoHabitacion;
        this.pagoInicial = 0;
        this.consumoAdicional = 0;
    }

    public void agregarConsumo(double monto) {
        this.consumoAdicional += monto;
    }

    public double getTotal() {
        return pagoHabitacion + consumoAdicional;
    }

    public double getSaldoRestante() {
        return getTotal() - pagoInicial;
    }

    // getters y setters
}