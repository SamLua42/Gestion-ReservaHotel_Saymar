package util_1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import modelo_1.Habitacion;

public class ArchivoHabitaciones {

    private static final String RUTA = "habitaciones.csv";

    // Única responsabilidad: leer el CSV y devolver lista de Habitaciones
    public static List<Habitacion> obtenerHabitaciones() {

        List<Habitacion> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(RUTA))) {

            String linea;

            // Saltar encabezado
            br.readLine();

            while ((linea = br.readLine()) != null) {

                String[] partes = linea.split(";");

                int numero = Integer.parseInt(partes[0].trim());
                String tipo = partes[1].trim();
                String estado = partes[2].trim();
                String precioTexto = partes[3].replaceAll("[^0-9.]", "");
                double precio = Double.parseDouble(precioTexto);

                lista.add(new Habitacion(numero, tipo, estado, precio));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return lista;
    }
}