package Biblioteca_universitaria;

public class Estudiante {
    private String codigo;
    private String nombre;

    public Estudiante(String nombre, String codigo) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public void mostrarInfo() {
        System.out.println(nombre);
    }

    @Override
    public String toString() {
        return  nombre ;
    }
    

    public String getNombre() {
        return nombre;
    }

    public String getCodigo() {
        return codigo;
    }
}
