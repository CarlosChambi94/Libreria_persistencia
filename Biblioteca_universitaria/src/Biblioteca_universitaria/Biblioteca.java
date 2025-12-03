package Biblioteca_universitaria;

public class Biblioteca {
    private String nombre;
    private Libro[] libros;
    private Autor[] autores;
    private Prestamo[] prestamos = new Prestamo[100];
    private Horario horario;
    private int nrolibros, nroautores, nroprestamo;

    public Biblioteca(String nombre, int maxlibro, int maxautor, int maxprestamo, String diaapertura ,
                      String apertura, String cierre){
        this.nombre= nombre;
        this.nroautores=0;
        this.nroprestamo= 0 ;
        this.nrolibros=0;
        this.horario = new Horario(diaapertura, apertura, cierre);
        this.libros= new Libro[maxlibro];
        this.autores= new Autor[maxautor];
        this.prestamos = new Prestamo[maxprestamo];
    }
    public void agregarLibro(Libro libro){
        if(nrolibros< libros.length){
        libros[nrolibros] = libro;
        nrolibros++;
            System.out.println("Libro agregado: " + libro.getTitulo());
        }

        else {
            System.out.println("no hay espacio para mas libros ");
        }
    }
    
    public String mostrarLibros() {
    String lista = "";

    if (nrolibros == 0) {
        lista = "No hay libros registrados.";
    } else {
        for (int i = 0; i < nrolibros; i++) {
            lista += libros[i].toString() + "\n";
        }
    }

    return lista;
}
    
    
    public void agregarAutor(Autor autor){
        if(nroautores < autores.length){
        autores[nroautores] = autor ;
        nroautores++;
            System.out.println("Autor agregado: " + autor.getNombre());}

        else {
            System.out.println("no hay mas espacio para mas docentes ");
        }
    }
    public void prestarLibro(Estudiante estudiante , Libro libro){
        prestamos[nroprestamo] = new Prestamo(estudiante.getNombre(), estudiante.getCodigo(), 
        libro.getTitulo(), libro.getISBN());
        nroprestamo++;
    }

    public void mostrarEstado(){
        System.out.println("**** Mostrando biblioteca ****");
        System.out.println("EL horario de atencion");
        horario.mostrarHorario();

        System.out.println("Nuestros libros");
        for(int i = 0 ; i < libros.length ; i++){
            if(libros[i] != null) {
                System.out.println(libros[i].getTitulo());
            }
        }
        System.out.println("Nuetros autores");
        for(int i = 0; i < autores.length ; i++){
            if(autores[i] != null) {
                autores[i].mostrarInfo();
            }
        }
        System.out.println("Prestamos");
        for(int i = 0  ; i  < prestamos.length ; i++){
            if (prestamos[i] != null) {
                prestamos[i].mostrarInfo();
            }
        }

    }

    public void cerraBiblioteca(){
        System.out.println(" Cerrando la biblioteca " + nombre + " Los prestamos terminan ");
        prestamos = new Prestamo[10];
        nroprestamo = 0;
    }



}
