package modelo_1;
import java.util.List;
import java.util.ArrayList;

public class Reserva {

    private String codigo;
    private String dni;
    private String nombre;
    private String celular;
    private String correo;
    private String tipoHabitacion;
    private String numeroHabitacion;
    private String fechaIngreso;
    private String fechaSalida;
    private String fechaRegistro;
    private String pagoHabitacion;
    private String estadoReserva;
    private String EstadoHabitacion;
    private double TotalEstadiaCI;
    private double MontoInicial;//RESERVADA O CANCELADA
    private double consumoExtra; // gastos adicionales del huésped
    private double pagoTotal;    // total general: estadía + consumo extra
    
    private double adelanto; // <-- agregar
    
    private List<Consumo> consumos = new ArrayList<>(); // <-- lista de consumos

   

   
    public Reserva(String codigo, String dni, String nombre, String celular,String correo, String tipoHabitacion, String numeroHabitacion,String fechaIngreso, String fechaSalida,
                   String fechaRegistro, String pagoHabitacion, String estadoReserva) {
      this.codigo = codigo;
      this.dni = dni;
      this.nombre = nombre;
      this.celular = celular;
      this.correo = correo;
      this.tipoHabitacion = tipoHabitacion;
      this.numeroHabitacion = numeroHabitacion;
      this.fechaIngreso = fechaIngreso;
      this.fechaSalida = fechaSalida;
      this.fechaRegistro = fechaRegistro;
      this.pagoHabitacion = pagoHabitacion;
      this.estadoReserva = estadoReserva;}

    
 // Nuevo constructor con pagos
    public Reserva(String codigo, String dni, String nombre, String celular, String correo,
                   String tipoHabitacion, String numeroHabitacion,
                   String fechaIngreso, String fechaSalida, String fechaRegistro,
                   double TotalEstadiaCI, double MontoInicial, String estadoReserva, String EstadoHabitacion) {
        this.codigo = codigo;
        this.dni = dni;
        this.nombre = nombre;
        this.celular = celular;
        this.correo = correo;
        this.tipoHabitacion = tipoHabitacion;
        this.numeroHabitacion = numeroHabitacion;
        this.fechaIngreso = fechaIngreso;
        this.fechaSalida = fechaSalida;
        this.fechaRegistro = fechaRegistro;
        this.TotalEstadiaCI = TotalEstadiaCI;
        this.MontoInicial = MontoInicial;
        this.estadoReserva = estadoReserva;
        this.EstadoHabitacion = EstadoHabitacion;
    }
    
  
//GETTERS============
    public String getCodigo() { return codigo; }
    public String getDni() { return dni; }
    public String getNombre() { return nombre; }
    public String getCelular() { return celular; }
    public String getCorreo() { return correo; }
    public String getTipoHabitacion() { return tipoHabitacion; }
    public String getNumeroHabitacion() { return numeroHabitacion; }
    public String getFechaIngreso() { return fechaIngreso; }
    public String getFechaSalida() { return fechaSalida; }
    public String getFechaRegistro() { return fechaRegistro; }
    public String getPagoHabitacion() { return pagoHabitacion; }
    public double getTotalEstadiaCI() { return TotalEstadiaCI; } 
    public double getMontoInicial() { return MontoInicial; } 
    public String getEstadoReserva() { return estadoReserva; } 
    public String getEstadoHabitacion() { return EstadoHabitacion; } 
    public double getAdelanto() { return adelanto; }
    public List<Consumo> getConsumos() { return consumos; }
    
    
 //SETTER PARA ACTULIZAR ESTADO========   
    public void setDni(String dni) {
           this.dni = dni;}
    
    public void setNombre(String nombre) {
    		this.nombre = nombre;}
    
    public void setCelular(String celular) {
        this.celular = celular;}
    
   public void setCorreo(String correo) {
         this.correo = correo;}
   
     public void setTipoHabitacion(String tipoHabitacion) {
          this.tipoHabitacion = tipoHabitacion;}
     
     public void setNumeroHabitacion(String numeroHabitacion) {
           this.numeroHabitacion = numeroHabitacion;}
     
      public void setFechaIngreso(String fechaIngreso) {
           this.fechaIngreso = fechaIngreso;}
      
     public void setFechaSalida(String fechaSalida) {
           this.fechaSalida = fechaSalida;}
                            
      
      public void setFechaRegistro(String fechaRegistro) {
          this.fechaRegistro = fechaRegistro;}
      
      public void setPagoHabitacion(String pagoHabitacion) {
          this.pagoHabitacion = pagoHabitacion;}
      
      public void setTotalEstadiaCI(double TotalEstadiaCI) {
          this.TotalEstadiaCI = TotalEstadiaCI;}
      
      public void setMontoInicial(double MontoInicial) {
          this.MontoInicial = MontoInicial;}
       
    public void setEstadoReserva(String estadoReserva) {
           this.estadoReserva = estadoReserva;}
    
    public void setEstadoHabitacion(String EstadoHabitacion) {
        this.EstadoHabitacion = EstadoHabitacion;}
    
    
    public double getConsumoExtra() {
        return consumoExtra;
    }

    public void setConsumoExtra(double consumoExtra) {
        this.consumoExtra = consumoExtra;
    }

    public double getPagoTotal() {
        return pagoTotal;
    }

    public void setPagoTotal(double pagoTotal) {
        this.pagoTotal = pagoTotal;
    }
    
    public void setAdelanto(double adelanto) {
    	this.adelanto = adelanto; }
    
    public void setConsumos(List<Consumo> consumos) {
    	this.consumos = consumos; }
    
    
    
    
    
}