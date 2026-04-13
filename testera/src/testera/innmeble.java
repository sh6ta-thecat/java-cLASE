/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testera;

import java.time.LocalDate;
import javax.swing.JOptionPane;

/**
 *
 * @author UPSJB
 */
public class innmeble {
    String idr;// identificador
    float area;
    String dirc;// direccion
    LocalDate fecha;

    public String getIdr() {
        return idr;
    }

    public void setIdr(String idr) {
        this.idr = idr;
    }

    public float getArea() {
        return area;
    }

    public void setArea(float area) {
        this.area = area;
    }

    public String getDirc() {
        return dirc;
    }

    public void setDirc(String dirc) {
        this.dirc = dirc;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    static int nro = 0;

    public innmeble() {
        idr = "IM-%d-$d".formatted(LocalDate.now().getYear(), nro++);
    }

    public innmeble(float area, String dirc, LocalDate fecha) {
        this();
        this.area = area;
        this.dirc = dirc;
        this.fecha = fecha;
    }

    public boolean validarFecha(String fecha) {
        var estado = false;
        if (fecha.matches("\\d[2]/\\d[2]/\\d[4]")) {
            estado = true;
            this.fecha = LocalDate.parse(fecha);
        } else {
            JOptionPane.showMessageDialog(null, "Fecha invalida");
            estado = false;
        }
        return estado;
    }

}
