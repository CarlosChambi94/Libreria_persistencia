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
public class GestorLibros {
    private Libro[] libros;
    private String ruta = "libros.json";
    private Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public GestorLibros() {
        libros = cargarArchivo();
    }

    //  Cargar el archivo JSON
    private Libro[] cargarArchivo() {
        try (FileReader reader = new FileReader(ruta)) {
            return gson.fromJson(reader, Libro[].class);
        } catch (Exception e) {
            guardarArchivo();
            return new Libro[0];
        }
    }

    //  Guardar el arreglo completo en JSON
    private void guardarArchivo() {
        try (FileWriter writer = new FileWriter(ruta)) {
            gson.toJson(libros, writer);
            System.out.println("JSON creado .");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Mostrar las personas en consola
    public void mostrarPersonas() {
        System.out.println("***LISTA ACTUAL DE LOS LIBRO***");
        for (Libro p : libros) {
            System.out.println(
                "Titulo: " + p.getTitulo()+ ", ISBN: " + p.getISBN()
            );
        }
        System.out.println("*************************");
    }

    //  Agregar persona dinámicamente
    public void agregarPersona(Libro nueva) {
        Libro[] nuevoArreglo = new Libro[libros.length + 1];

        for (int i = 0; i < libros.length; i++) {
            nuevoArreglo[i] = libros[i];
        }

        nuevoArreglo[libros.length] = nueva;

        libros = nuevoArreglo;

        guardarArchivo();   // guarda JSON
        mostrarPersonas();  //  muestra en consola
    }

    public Libro[] getPersonas() {
        return libros ;
    }
}
