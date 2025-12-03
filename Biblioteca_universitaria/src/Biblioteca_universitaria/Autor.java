package Biblioteca_universitaria;

public class Autor {
    private String nombre , nacionalidad;

    public Autor(String nombre, String nacionalidad) {
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
    }

    public void mostrarInfo(){
        System.out.println("Nomber: " + nombre + " Nacionalidad: " + nacionalidad);
    }

    public String getNombre() {
        return nombre;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }
}
