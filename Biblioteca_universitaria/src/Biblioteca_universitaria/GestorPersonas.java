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

public class GestorPersonas { 

    private Estudiante[] personas;
    private String ruta = "estudiante.json";
    private Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public GestorPersonas() {
        personas = cargarArchivo();
    }

    //  Cargar el archivo JSON
    private Estudiante[] cargarArchivo() {
        try (FileReader reader = new FileReader(ruta)) {
            return gson.fromJson(reader, Estudiante[].class);
        } catch (Exception e) {
            return new Estudiante[0];
        }
    }

    //  Guardar el arreglo completo en JSON
    private void guardarArchivo() {
        try (FileWriter writer = new FileWriter(ruta)) {
            gson.toJson(personas, writer);
            System.out.println("JSON creado .");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Mostrar las personas en consola
    public void mostrarPersonas() {
        System.out.println("***LISTA ACTUAL DE PERSONAS***");
        for (Estudiante p : personas) {
            System.out.println(
                "Nombre: " + p.getNombre() + ", Apellido: " + p.getCodigo()
            );
        }
        System.out.println("*************************");
    }

    //  Agregar persona dinámicamente
    public void agregarPersona(Estudiante nueva) {
        Estudiante[] nuevoArreglo = new Estudiante[personas.length + 1];
       
        for (int i = 0; i < personas.length; i++) {
            nuevoArreglo[i] = personas[i];
        }

        nuevoArreglo[personas.length] = nueva;

        personas = nuevoArreglo;

        guardarArchivo();   //  guarda JSON
        mostrarPersonas();  //  muestra en consola
    } 

    public Estudiante[] getPersonas() {
        return personas;
    }
}
