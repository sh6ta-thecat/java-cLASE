/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testera;

import java.time.LocalDate;

/**
 *
 * @author UPSJB
 */
public class casas extends innmeble {

    int habs; // numero de habitaciones
    String arren; // arrendatario
    String tipo;
    String correo;

    public casas(float area, String dirc, LocalDate fecha, int habs, String arren, String tipo, String correo) {
        super(area, dirc, fecha);
        this.habs = habs;
        this.arren = arren;
        this.tipo = tipo;
        this.correo = correo;
    }

    public String FilaDatos() {
        return "ID: %s | Area: %f | Fecha: %s | NroHaB: %d"
                + " | Arrendatario: %s | Email: %s%n".formatted(getIdr(), getArea(), getFecha().toString(),
                        habs, arren, correo);
    }

    public int getHabs() {
        return habs;
    }

    public void setHabs(int habs) {
        this.habs = habs;
    }

    public String getArren() {
        return arren;
    }

    public void setArren(String arren) {
        this.arren = arren;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

}
