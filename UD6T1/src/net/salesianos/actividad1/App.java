package net.salesianos.actividad1;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
import net.salesianos.actividad1.reparacion.Reparacion;

public class App {
    public static void main(String[] args) {
        Queue<Reparacion> colaPendientes = new LinkedList<>();

        colaPendientes.add(new Reparacion("R001", "Netanyahu", "Cambio de pantalla", false));
        colaPendientes.add(new Reparacion("R002", "Epstein", "Batería dañada", true));
        colaPendientes.add(new Reparacion("R003", "Diddy", "Teclado roto", false));
        colaPendientes.add(new Reparacion("R004", "Maduro", "Puerto de carga", true));

        System.out.println("Pendientes: " + colaPendientes);

        System.out.println("Siguiente: " + colaPendientes.peek());

        Stack<Reparacion> historial = new Stack<>();
        historial.push(colaPendientes.poll());
        historial.push(colaPendientes.poll());

        System.out.println("Quedan en cola: " + colaPendientes.size());

        System.out.println("Última atendida: " + historial.peek());

        Reparacion extraida = historial.pop();
        System.out.println("Extraída del historial: " + extraida);

        System.out.println("¿Cola vacía?: " + colaPendientes.isEmpty());
    }
}