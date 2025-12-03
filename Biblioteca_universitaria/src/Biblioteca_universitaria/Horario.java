package Biblioteca_universitaria;

public class Horario {
    private String diasAPertura;
    private String apertura, cierre;

    public Horario(String diasAPertura, String apertura, String cierre) {
        this.diasAPertura = diasAPertura;
        this.apertura = apertura;
        this.cierre = cierre;
    }
    public void mostrarHorario(){
        System.out.println("Dias de apertura: " + diasAPertura + "Hora de apertura: " + apertura + " Horario de cierre " + cierre);
    }
}
