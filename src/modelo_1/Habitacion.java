package modelo_1;

public class Habitacion {
	private int numero;
    private String tipo;
    private String estado;
    private double precio;
    

    // CONSTRUCTOR
    public Habitacion(int numero, String tipo, String estado, double precio) {
        this.numero = numero;
        this.tipo = tipo;
        this.estado = estado;
        this.precio = precio;
    }

    // GETTERS
    public int getNumero() {
        return numero;
    }

    public String getTipo() {
        return tipo;
    }

    public String getEstado() {
        return estado;
    }
    
    public double getPrecio() {
        return precio;
    }


    // SETTERS
    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

}
