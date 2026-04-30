package net.salesianos.actividad3;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import net.salesianos.actividad3.videojuego.Videojuego;

public class App {
    public static void main(String[] args) {
        String nombreFichero = "videojuego.csv";
        ArrayList<Videojuego> listaVideojuegos = new ArrayList<>();

        try {
            List<String> lineas = Files.readAllLines(Path.of(nombreFichero));

            for (int i = 1; i < lineas.size(); i++) {
                String[] datos = lineas.get(i).split(",");
                String titulo = datos[0].trim();
                String genero = datos[1].trim();
                double horas = Double.parseDouble(datos[2].trim());

                listaVideojuegos.add(new Videojuego(titulo, genero, horas));
            }

            int totalJuegos = listaVideojuegos.size();
            double sumaHoras = 0;
            Videojuego masHoras = listaVideojuegos.get(0);

            for (Videojuego v : listaVideojuegos) {
                sumaHoras += v.getHorasJugadas();
                if (v.getHorasJugadas() > masHoras.getHorasJugadas()) {
                    masHoras = v;
                }
            }

            double media = sumaHoras / totalJuegos;

            String resumen = "Total videojuegos: " + totalJuegos + "\n" +
                             "Total horas: " + sumaHoras + "\n" +
                             "Media horas: " + media + "\n" +
                             "Más jugado: " + masHoras.getTitulo();

            Files.writeString(Path.of("resumen_videojuego.txt"), resumen);
            Files.writeString(Path.of("log_videojuego.txt"), "Ejecución correcta\n", StandardOpenOption.APPEND);

            System.out.println("Ficheros generados con éxito.");

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}