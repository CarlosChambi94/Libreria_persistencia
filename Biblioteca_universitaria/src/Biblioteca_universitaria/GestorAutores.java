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
public class GestorAutores {
    
    private Autor[] autor;
    private String ruta = "autor.json";
    private Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public GestorAutores() {
        autor = cargarArchivo();
    }

    //  Cargar el archivo JSON
    private Autor[] cargarArchivo() {
        try (FileReader reader = new FileReader(ruta)) {
            return gson.fromJson(reader, Autor[].class);
        } catch (Exception e) {
            guardarArchivo();
            return new Autor[0];
        }
    }

    //  Guardar el arreglo completo en JSON
    private void guardarArchivo() {
        try (FileWriter writer = new FileWriter(ruta)) {
            gson.toJson(autor, writer);
            System.out.println("JSON creado .");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Mostrar las personas en consola
    public void mostrarPersonas() {
        System.out.println("***LISTA ACTUAL DE AUTORES***");
        for (Autor p : autor) {
            System.out.println(
                "Nombre: " + p.getNombre() + ", Nacionalidad: " + p.getNacionalidad()
            );
        }
        System.out.println("*************************");
    }

    //  Agregar persona dinámicamente
    public void agregarPersona(Autor nueva) {
        Autor[] nuevoArreglo = new Autor[autor.length + 1];

        for (int i = 0; i < autor.length; i++) {
            nuevoArreglo[i] = autor[i];
        }

        nuevoArreglo[autor.length] = nueva;

        autor = nuevoArreglo;

        guardarArchivo();   
        mostrarPersonas();  
    }

    public Autor[] getPersonas() {
        return autor ;
    }
}
