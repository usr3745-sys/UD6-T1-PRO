package net.salesianos.actividad2;
import net.salesianos.actividad2.asistente.Asistente;

import java.util.*;


public class App {
    public static void main(String[] args) {
        Map<String, Set<Asistente>> grupos = new HashMap<>();

        List<Asistente> datosEntrada = new ArrayList<>();
        datosEntrada.add(new Asistente("111A", "Arhamys", "DAM1"));
        datosEntrada.add(new Asistente("222B", "Sergio", "DAM1"));
        datosEntrada.add(new Asistente("333C", "Nick", "DAW1"));
        datosEntrada.add(new Asistente("111A", "Yeseina repetida", "DAM2"));
        datosEntrada.add(new Asistente("444D", "Daniel", "DAW1"));
        datosEntrada.add(new Asistente("555E", "DJ Luhan", "DAM1"));

        for (Asistente a : datosEntrada) {
            if (!grupos.containsKey(a.getGrupo())) {
                grupos.put(a.getGrupo(), new HashSet<>());
            }
            grupos.get(a.getGrupo()).add(a);
        }

        System.out.println("Asistentes por grupo:");
        for (String grupo : grupos.keySet()) {
            System.out.println("Grupo " + grupo + ": " + grupos.get(grupo).size() + " asistentes.");
        }

        String buscar = "ASIR1";
        if (grupos.containsKey(buscar)) {
            System.out.println("El grupo " + buscar + " existe.");
            grupos.remove(buscar);
        } else {
            System.out.println("El grupo " + buscar + " no existe.");
        }

        System.out.println("Claves actuales del mapa: " + grupos.keySet());
    }
}