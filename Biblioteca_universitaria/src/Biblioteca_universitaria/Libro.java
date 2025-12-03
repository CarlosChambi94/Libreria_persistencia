package Biblioteca_universitaria;

public class Libro {
    private String titulo ;
    private String ISBN;
    private Pagina[] paginas;

    public Libro(String titulo, String ISBN) {
        this.titulo = titulo;
        this.ISBN = ISBN;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getISBN() {
        return ISBN;
    }

    
   
    


 
}
