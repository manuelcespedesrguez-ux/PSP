package Seguntri.TCPOO1.Nota;

import java.util.ArrayList;

public class LogicaNota {

    public double calcularMediaCurso(ArrayList<Asignatura> asignaturas, int curso) {
        double suma = 0;
        int contador = 0;

        for (Asignatura asig : asignaturas) {
            if (asig.getCurso() == curso) {
                suma += asig.getNota();
                contador++;
            }
        }
        return (contador > 0) ? (suma / contador) : 0.0;
    }

    public double calcularMediaTotal(ArrayList<Asignatura> asignaturas) {
        if (asignaturas == null || asignaturas.isEmpty()) {
            return 0.0;
        }
        double sumaTotal = 0;
        for (Asignatura asig : asignaturas) {
            sumaTotal += asig.getNota();
        }
        return sumaTotal / asignaturas.size();
    }
}