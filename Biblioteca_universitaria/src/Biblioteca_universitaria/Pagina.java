package Biblioteca_universitaria;

public class Pagina {
    private int  numeroPagina;
    private String contenidoPagina;

    public Pagina(int numeroPagina, String contenidoPagina) {
        this.numeroPagina = numeroPagina;
        this.contenidoPagina = contenidoPagina;
    }
    public void mostrarPagina(){
        System.out.println("Numero de pagina;" +numeroPagina + "Contenido de la pagina: " + contenidoPagina);
    }

}
