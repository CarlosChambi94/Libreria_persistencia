package Biblioteca_universitaria;


public class Prestamo {
    private String fechaPrestamo, fechaDevolucion;
    private Estudiante estudiante;
    private Libro libro ;

    public Prestamo(String nombE, String codigo, String titulo , String barra ){
        this.estudiante = new Estudiante(nombE, codigo);
        this.libro = new Libro(titulo, barra);
        this.fechaPrestamo = "11/9/2001";
        this.fechaDevolucion = "2/2/2002";
    }

    public void mostrarInfo(){
        System.out.println("Prestamo de " + libro.getTitulo() + " a " + estudiante.getNombre());
        System.out.println("Fecha de prestamo " + fechaPrestamo + " Fecha devolucion " + fechaDevolucion);
    }
}
