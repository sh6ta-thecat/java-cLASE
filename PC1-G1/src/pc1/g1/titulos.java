/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pc1.g1;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author UPSJB
 */
public class titulos {
    String nome, developer, poe;// nombre, desarrollador, pais de origen del estudio
    int anioL, levs; // año de lanzamiento, niveles
    LocalDate regF; // Fecha de regstro
    String dif; // dificultad: pacifico, facil, normal, dificil,

    public titulos() {
    }

    public titulos(String nome, String developer, String poe, int anioL, int levs, LocalDate regF, String dif) {
        this.nome = nome;
        this.developer = developer;
        this.poe = poe;
        this.anioL = anioL;
        this.levs = levs;
        this.regF = regF;
        this.dif = dif;
    }

    /*
     * xd inicio
     * El nombre del videojuego deberá empezar por la letra c hasta la y, en
     * minúscula.
     */
    public boolean valnom() {
        if (nome == null || nome.isEmpty())
            return false;
        char inicial = nome.charAt(0);
        return inicial >= 'c' && inicial <= 'y';
    }
    /* fin de cy */

    /*
     * inicio años de videojuego:
     * admision de videojuegos con un rango de 5 a 9 años
     */
    public boolean antval() {
        int anioac = LocalDate.now().getYear();
        int anti = anioac - anioL;
        return anti >= 5 && anti <= 9;
    }
    /* fin de 5 y 9 */

    /*
     * Inicio: formato de fecha
     * Gestionar el formato EEUU - MM/DD/AAAA
     */
    public String fefor() {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        return regF.format(dtf);
    }
    /* fin fecha eu */

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDeveloper() {
        return developer;
    }

    public void setDeveloper(String developer) {
        this.developer = developer;
    }

    public String getPoe() {
        return poe;
    }

    public void setPoe(String poe) {
        this.poe = poe;
    }

    public int getAnioL() {
        return anioL;
    }

    public void setAnioL(int anioL) {
        this.anioL = anioL;
    }

    public int getLevs() {
        return levs;
    }

    public void setLevs(int levs) {
        this.levs = levs;
    }

    public LocalDate getRegF() {
        return regF;
    }

    public void setRegF(LocalDate regF) {
        this.regF = regF;
    }

    public String getDif() {
        return dif;
    }

    public void setDif(String dif) {
        this.dif = dif;
    }

}
