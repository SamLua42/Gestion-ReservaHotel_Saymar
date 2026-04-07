package modelo_1;

import java.time.LocalDate;



public class Cliente {

    private String nombre;
    private String dni;
    private String telefono;
    private int numeroHabitacion;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;

    public Cliente(String nombre, String dni, String telefono, int numeroHabitacion, LocalDate fechaEntrada, LocalDate fechaSalida) {
        this.nombre = nombre;
        this.dni = dni;
        this.telefono = telefono;
        this.numeroHabitacion = numeroHabitacion;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
    }

    public String getNombre() { return nombre; }
    public String getDni() { return dni; }
    public String getTelefono() { return telefono; }
    public int getnumeroHabitacion() { return numeroHabitacion;}
    public LocalDate getfechaEntrada() {return fechaEntrada;}
    public LocalDate getfechaSalida() { return fechaSalida;}

    public void setDni(String dni) {this.dni = dni;}
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public void setnumeroHabitacion(int numeroHabitacion) {this.numeroHabitacion = numeroHabitacion;}
    public void setfechaEntrada(LocalDate fechaEntrada) { this.fechaEntrada = fechaEntrada;}
    public void setfechaSalida(LocalDate fechaSalida) { this.fechaSalida = fechaSalida;}
    
    
   
    
    
    
}

