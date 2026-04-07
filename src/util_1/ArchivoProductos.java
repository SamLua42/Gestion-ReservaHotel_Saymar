package util_1;
import java.io.*;
import modelo_1.*;
import java.util.ArrayList;
import java.util.List;



public class ArchivoProductos {

    // lista estática para poder acceder desde otros lugares
    public static List<Producto> listaProductos = new ArrayList<>();

    // método estático para cargar productos desde CSV
    public static void cargarProductos(String archivoCSV) {
        listaProductos.clear(); // limpia antes de cargar
        try (BufferedReader br = new BufferedReader(new FileReader(archivoCSV))) {
            String linea;
            br.readLine(); // Salta la cabecera
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue; // Ignora líneas vacías
                String[] partes = linea.split(",");
                if (partes.length < 3) {
                    System.out.println("Línea inválida: " + linea);
                    continue;
                }
                String tipo = partes[0].trim();
                String nombre = partes[1].trim();
                double precio = Double.parseDouble(partes[2].trim());
                listaProductos.add(new Producto(tipo, nombre, precio));
            
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}