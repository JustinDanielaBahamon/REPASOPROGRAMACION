/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajoRefuerzo.POO;

/**
 *
 * @author JUSTINDANIELA
 */
import java.util.ArrayList;
import java.util.List;



class Estudiante {
    private final String nombre;

    public Estudiante(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}

class Docente {
    private final String nombre;

    public Docente(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}

class Curso {
    private final String nombreCurso;
    private final Docente docente;
    private final List<Estudiante> estudiantes;

    public Curso(String nombreCurso, Docente docente) {
        this.nombreCurso = nombreCurso;
        this.docente = docente;
        this.estudiantes = new ArrayList<>();
    }

    public void agregarEstudiante(Estudiante e) {
        estudiantes.add(e);
    }

    public void mostrarListado() {
        System.out.println("Curso: " + nombreCurso);
        System.out.println("Docente: " + docente.getNombre());
        System.out.println("Estudiantes:");
        for (Estudiante e : estudiantes) {
            System.out.println("- " + e.getNombre());
        }
    }
}

public class Academico {
    public static void main(String[] args) {
        Docente d = new Docente("Carlos Rodríguez");

        Curso curso = new Curso("Programación I", d);

        curso.agregarEstudiante(new Estudiante("María"));
        curso.agregarEstudiante(new Estudiante("Juan"));
        curso.agregarEstudiante(new Estudiante("Paula"));

        curso.mostrarListado();
    }
}

