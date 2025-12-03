/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Biblioteca_universitaria;

/**
 *
 * @author PC
 */
public class Prestando {
    private String enombre, ecodigo ; 
    private String lnombre, lisnb; 

    public Prestando(String enombre, String ecodigo, String lnombre, String lisnb) {
        this.enombre = enombre;
        this.ecodigo = ecodigo;
        this.lnombre = lnombre;
        this.lisnb = lisnb;
    }

    public String getEnombre() {
        return enombre;
    }

    public String getEcodigo() {
        return ecodigo;
    }

    public String getLnombre() {
        return lnombre;
    }

    public String getLisnb() {
        return lisnb;
    }
    
}
