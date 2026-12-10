package Seguntri.TCPOO1.Nota;

import java.io.Serializable;

public class Asignatura implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private String nombre;
    private int curso; 
    private double nota;

    public Asignatura(String nombre, int curso) {
        this.nombre = nombre;
        this.curso = curso;
    }

    public boolean setNota(double nota) {
        if (nota >= 0 && nota <= 10) {
            this.nota = nota;
            return true;
        }
        return false;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCurso() {
        return curso;
    }

    public double getNota() {
        return nota;
    }
}
