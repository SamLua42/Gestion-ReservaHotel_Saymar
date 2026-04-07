package util_1;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import modelo_1.Reserva;

public class ArchivoReservas {

    // OBTENER RESERVAS
    public static List<Reserva> obtenerReservas() {

        List<Reserva> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("reservas.csv"))) {

            String linea;
            br.readLine(); // saltar encabezado

            while ((linea = br.readLine()) != null) {

                if (linea.trim().isEmpty()) continue;

                String[] datos = linea.split(",");
                if (datos.length < 12) continue;

                Reserva r = new Reserva(
                        datos[0],
                        datos[1],
                        datos[2],
                        datos[3],
                        datos[4],
                        datos[5],
                        datos[6],
                        datos[7],
                        datos[8],
                        datos[9],
                        datos[10],
                        datos[11]
                );

                lista.add(r);
            }

        } catch (IOException e) {
            System.out.println("No hay reservas aún.");
        }

        return lista;
    }

    // GUARDAR RESERVA
    public static void guardarReserva(Reserva r) {

        try (FileWriter fw = new FileWriter("reservas.csv", true)) {

            fw.write(
                    r.getCodigo() + "," +
                    r.getDni() + "," +
                    r.getNombre() + "," +
                    r.getCelular() + "," +
                    r.getCorreo() + "," +
                    r.getTipoHabitacion() + "," +
                    r.getNumeroHabitacion() + "," +
                    r.getFechaIngreso() + "," +
                    r.getFechaSalida() + "," +
                    r.getFechaRegistro() + "," +
                    r.getPagoHabitacion() + "," +
                    r.getEstadoReserva() + "\n"
            );

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    
    
    public static void actualizarReserva(Reserva reservaActualizada) {

        String archivo = "reservas.csv";
        List<Reserva> lista = obtenerReservas();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {

            bw.write("codigo,dni,nombre,celular,correo,tipoHabitacion,numeroHabitacion,fechaIngreso,fechaSalida,fechaRegistro,pagoHabitacion,estadoReserva\n");

            for (Reserva r : lista) {

                if (r.getCodigo().equals(reservaActualizada.getCodigo())) {
                    r = reservaActualizada;
                }

                bw.write(
                    r.getCodigo() + "," +
                    r.getDni() + "," +
                    r.getNombre() + "," +
                    r.getCelular() + "," +
                    r.getCorreo() + "," +
                    r.getTipoHabitacion() + "," +
                    r.getNumeroHabitacion() + "," +
                    r.getFechaIngreso() + "," +
                    r.getFechaSalida() + "," +
                    r.getFechaRegistro() + "," +
                    r.getPagoHabitacion() + "," +
                    r.getEstadoReserva() + "\n"
                );
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    
    
    
 // En ArchivoReservas.java
    public static void guardarEnCheckin(Reserva reserva) {
        File archivo = new File("checkin.csv");
        boolean existe = archivo.exists();

        try (FileWriter fw = new FileWriter(archivo, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {

            // Escribir encabezado si el archivo no existe
            if (!existe) {
                out.println("codigoReserva,nombre,dni,celular,tipoHabitacion,numeroHabitacion,fechaIngreso,fechaSalida,montoInicial,estadoHabitacion");
            }

            // Escribir datos del check-in
            out.printf("%s,%s,%s,%s,%s,%s,%s,%s,%.2f,%s%n",
                reserva.getCodigo(),
                reserva.getNombre(),
                reserva.getDni(),
                reserva.getCelular(),
                reserva.getTipoHabitacion(),
                reserva.getNumeroHabitacion(),
                reserva.getFechaIngreso(),
                reserva.getFechaSalida(),
                reserva.getMontoInicial(),
                reserva.getEstadoHabitacion()
            );

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    public static void guardarEnCheckout(Reserva reserva) {
        File archivo = new File("checkout.csv");
        boolean existe = archivo.exists();

        try (FileWriter fw = new FileWriter(archivo, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {

            // Encabezado
            if (!existe) {
                out.println("codigoReserva,nombre,dni,celular,tipoHabitacion,numeroHabitacion,fechaIngreso,fechaSalida,totalEstadia,montoInicial,consumoExtra,pagoTotal,estadoHabitacion");
            }

            // Calcular pago total general
            double pagoTotal = reserva.getTotalEstadiaCI() + reserva.getConsumoExtra();
            reserva.setPagoTotal(pagoTotal);

            // Escribir datos
            out.printf("%s,%s,%s,%s,%s,%s,%s,%s,%.2f,%.2f,%.2f,%.2f,%s%n",
                reserva.getCodigo(),
                reserva.getNombre(),
                reserva.getDni(),
                reserva.getCelular(),
                reserva.getTipoHabitacion(),
                reserva.getNumeroHabitacion(),
                reserva.getFechaIngreso(),
                reserva.getFechaSalida(),
                reserva.getTotalEstadiaCI(),
                reserva.getMontoInicial(),
                reserva.getConsumoExtra(),
                reserva.getPagoTotal(),
                reserva.getEstadoHabitacion()
            );

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    
    
    public static void guardarEnCheckout(Reserva reserva, double consumoExtra, double pagoTotal) {
        reserva.setConsumoExtra(consumoExtra);
        reserva.setPagoTotal(pagoTotal);
        guardarEnCheckout(reserva); // llama al método original que ya escribe en CSV
    }
    
    
    
    
    
}