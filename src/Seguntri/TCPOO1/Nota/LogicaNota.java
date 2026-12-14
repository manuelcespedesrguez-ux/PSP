package Seguntri.TCPOO1.Nota;

import java.util.ArrayList;

public class LogicaNota {

    public int calcularMediaCurso(ArrayList<Asignatura> asignaturas, int curso) {
        double suma = 0;
        int contador = 0;

        for (Asignatura asig : asignaturas) {
            if (asig.getCurso() == curso) {
                suma += asig.getNota();
                contador++;
            }
        }
        double media = (contador > 0) ? (suma / contador) : 0.0;
        return redondearPersonalizado(media);
    }

    public int calcularMediaTotal(ArrayList<Asignatura> asignaturas) {
        if (asignaturas == null || asignaturas.isEmpty()) {
            return 0;
        }
        double sumaTotal = 0;
        for (Asignatura asig : asignaturas) {
            sumaTotal += asig.getNota();
        }
        double media = sumaTotal / asignaturas.size();
        return redondearPersonalizado(media);
    }

    private int redondearPersonalizado(double valor) {
        int parteEntera = (int) valor;
        double decimales = valor - parteEntera;
        
        if (decimales > 0.75) {
            return parteEntera + 1;
        }
        return parteEntera;
    }
}