/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Biblioteca_universitaria;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;


public class GestorPrestamos {
    private Estudiante[] estudiantes;
    private Libro[] libros; 
    private Prestando[] prestamos;  // cambiado a Prestando

    private final String rutaPrestamos = "prestamos.json";
    private Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public GestorPrestamos() {
        estudiantes = new Estudiante[0];
        libros = new Libro[0];
        prestamos = cargarPrestamos();
    }

    // Cargar préstamos existentes
    private Prestando[] cargarPrestamos() {
        try (FileReader reader = new FileReader(rutaPrestamos)) {
            Prestando[] array = gson.fromJson(reader, Prestando[].class);
            return array != null ? array : new Prestando[0];
        } catch (IOException e) {
            return new Prestando[0];
        }
    }

    // Guardar en JSON
    private void guardarPrestamos() {
        try (FileWriter writer = new FileWriter(rutaPrestamos)) {
            gson.toJson(prestamos, writer);
            System.out.println("JSON de préstamos actualizado.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Agregar estudiante si no existe
    private void agregarEstudiante(Estudiante e) {
        estudiantes = Arrays.copyOf(estudiantes, estudiantes.length + 1);
        estudiantes[estudiantes.length - 1] = e;
    }

    // Agregar libro si no existe
    private void agregarLibro(Libro l) {
        libros = Arrays.copyOf(libros, libros.length + 1);
        libros[libros.length - 1] = l;
    }

    // Método unificado: prestar libro
    public void prestarLibro(Estudiante estudiante, Libro libro) {
        agregarEstudiante(estudiante);
        agregarLibro(libro);

        Prestando p = new Prestando(estudiante.getNombre(), estudiante.getCodigo(),libro.getTitulo() ,libro.getISBN() ); 
        prestamos = Arrays.copyOf(prestamos, prestamos.length + 1);
        prestamos[prestamos.length - 1] = p;

        guardarPrestamos();

        System.out.println("Préstamo registrado: " + estudiante.getNombre() + " -> " + libro.getTitulo());
    }

    // Mostrar todos los préstamos
    public void mostrarPrestamos() {
        System.out.println("=== LISTA DE PRÉSTAMOS ===");
        for (Prestando p : prestamos) {
            System.out.println(p.getEnombre() + " -> " + p.getLnombre());
        }
        System.out.println("===========================");
    }
}
