/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajoRefuerzo.POO.Razonamiento;

/**
 *
 * @author JUSTINDANIELA
 */
import java.util.ArrayList;
import java.util.List;


class Tarea {
    private final String nombre;
    private final String prioridad;
    private boolean completada;

    public Tarea(String nombre, String prioridad) {
        this.nombre = nombre;
        this.prioridad = prioridad;
        this.completada = false;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public boolean isCompletada() {
        return completada;
    }

    public void completar() {
        this.completada = true;
    }
}

class Planificador {
    private List<Tarea> tareas;

    public Planificador() {
        tareas = new ArrayList<>();
    }

    public void agregarTarea(Tarea t) {
        tareas.add(t);
    }

    public void completarTarea(String nombre) {
        for (Tarea t : tareas) {
            if (t.getNombre().equalsIgnoreCase(nombre)) {
                t.completar();
                return;
            }
        }
    }

    public void listarPendientes() {
        System.out.println("Tareas pendientes:");
        for (Tarea t : tareas) {
            if (!t.isCompletada()) {
                System.out.println("- " + t.getNombre() + " (Prioridad: " + t.getPrioridad() + ")");
            }
        }
    }

    public void listarCompletadas() {
        System.out.println("Tareas completadas:");
        for (Tarea t : tareas) {
            if (t.isCompletada()) {
                System.out.println("- " + t.getNombre());
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {

        Planificador p = new Planificador();

        p.agregarTarea(new Tarea("Estudiar Java", "Alta"));
        p.agregarTarea(new Tarea("Hacer ejercicio", "Media"));
        p.agregarTarea(new Tarea("Lavar ropa", "Baja"));

        p.completarTarea("Hacer ejercicio");

        p.listarPendientes();
        p.listarCompletadas();
    }
}


