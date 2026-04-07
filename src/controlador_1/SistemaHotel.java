package controlador_1;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import modelo_1.Habitacion;
import modelo_1.Reserva;
import util_1.ArchivoHabitaciones;
import util_1.ArchivoReservas;

public class SistemaHotel {

    private List<Habitacion> listaHabitaciones;
    private List<Reserva> listaReservas;
    private int contadorReservas;

    public SistemaHotel() {
        listaHabitaciones = new ArrayList<>(ArchivoHabitaciones.obtenerHabitaciones());
        listaReservas = new ArrayList<>(ArchivoReservas.obtenerReservas());
        contadorReservas = listaReservas.size() + 1;
    }

    // ================= HABITACIONES =================

    public int contarHabitacionesDisponibles() {
        int contador = 0;
        for (Habitacion h : listaHabitaciones) {
            if ("DISPONIBLE".equalsIgnoreCase(h.getEstado())) {
                contador++;
            }
        }
        return contador;
    }

    public List<String> obtenerTiposHabitacion() {
        List<String> tipos = new ArrayList<>();
        for (Habitacion h : listaHabitaciones) {
            if (!tipos.contains(h.getTipo())) {
                tipos.add(h.getTipo());
            }
        }
        return tipos;
    }

    public List<Integer> obtenerNumerosDisponibles(String tipoBuscado) {
        List<Integer> numeros = new ArrayList<>();
        for (Habitacion h : listaHabitaciones) {
            if (h.getTipo().equalsIgnoreCase(tipoBuscado)
                    && h.getEstado().equalsIgnoreCase("DISPONIBLE")) {
                numeros.add(h.getNumero());
            }
        }
        return numeros;
    }

    public double obtenerPrecioHabitacion(String tipo, int numero) {
        for (Habitacion h : listaHabitaciones) {
            if (h.getTipo().equalsIgnoreCase(tipo)
                    && h.getNumero() == numero) {
                return h.getPrecio();
            }
        }
        return 0.0;
    }

    // ================= RESERVAS =================

    public Reserva buscarReservaPorCodigo(String codigo) {
        for (Reserva r : listaReservas) {
            if (r.getCodigo().equals(codigo)) {
                return r;
            }
        }
        return null;
    }

    public String generarCodigoReserva() {
        String fecha = LocalDate.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String numero = String.format("%03d", contadorReservas);
        contadorReservas++;
        return "R-" + fecha + "-" + numero;}

    public boolean actualizarReserva(
            String codigo,
            String dni,
            String nombre,
            String celular,
            String correo,
            String tipoHabitacion,
            String numeroHabitacion,
            String fechaIngreso,
            String fechaSalida,
            String fechaRegistro,
            String pagoHabitacion,
            String estadoReserva) {
        Reserva r = buscarReservaPorCodigo(codigo);
        if (r == null) {
            return false;}
        r.setDni(dni);
        r.setNombre(nombre);
        r.setCelular(celular);
        r.setCorreo(correo);
        r.setTipoHabitacion(tipoHabitacion);
        r.setNumeroHabitacion(numeroHabitacion);
        r.setFechaIngreso(fechaIngreso);
        r.setFechaSalida(fechaSalida);
        r.setFechaRegistro(fechaRegistro);
        r.setPagoHabitacion(pagoHabitacion);
        r.setEstadoReserva(estadoReserva);

        ArchivoReservas.actualizarReserva(r);
        return true;}
       
    public void guardarReserva(
            String codigo,
            String dni,
            String nombre,
            String celular,
            String correo,
            String tipoHabitacion,
            String numeroHabitacion,
            String fechaIngreso,
            String fechaSalida,
            String fechaRegistro,
            String pagoHabitacion,
            String estadoReserva) {
        Reserva nueva = new Reserva(
                codigo,
                dni,
                nombre,
                celular,
                correo,
                tipoHabitacion,
                numeroHabitacion,
                fechaIngreso,
                fechaSalida,
                fechaRegistro,
                pagoHabitacion,
                estadoReserva
        );
        listaReservas.add(nueva);
        ArchivoReservas.guardarReserva(nueva);}
    
    
    public boolean actualizarEstadoReserva(String codigo, String nuevoEstado) {
        Reserva r = buscarReservaPorCodigo(codigo);
        if (r == null) {
            return false;}
        r.setEstadoReserva(nuevoEstado);
        ArchivoReservas.actualizarReserva(r);
        return true;}
    
    
    public List<String> obtenerCodigosReservasParaCheckIn() {
        List<String> codigos = new ArrayList<>();
        for (Reserva r : listaReservas) {
            if ("Reservada".equalsIgnoreCase(r.getEstadoReserva())) {
                codigos.add(r.getCodigo());}}
    return codigos;}
    
    
    
}






