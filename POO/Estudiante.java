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

public class Estudiante {
    private String nombre;
    private String programa;
    private ArrayList<Double> calificaciones;

    public Estudiante(String nombre, String programa) {
        this.nombre = nombre;
        this.programa = programa;
        this.calificaciones = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public String getPrograma() {
        return programa;
    }

    public ArrayList<Double> getCalificaciones() {
        return calificaciones;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrograma(String programa) {
        this.programa = programa;
    }

    public void agregarCalificacion(double nota) {
        calificaciones.add(nota);
    }

    public double calcularPromedio() {
        double suma = 0;
        for (double n : calificaciones) {
            suma += n;
        }
        return calificaciones.size() > 0 ? suma / calificaciones.size() : 0;
    }

    public boolean aprobo() {
        return calcularPromedio() >= 3.0;
    }
}
