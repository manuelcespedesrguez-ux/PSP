package Seguntri.TCPOO1.Casa;

import java.util.ArrayList;

public class LogicaCasa {
    
    public static int calcularPrecioCasa(Casa c) {
        int precio = (c.getHabitaciones() * 75) + (c.getBanos() * 50);
        if (c.isTieneTrastero()) {
            precio += 100;
        }
        return precio;
    }

    public static String generarValoracion(ArrayList<Casa> listaCasas) {
        int totalAlquileres = 0;
        String resultado = "";

        for (int i = 0; i < listaCasas.size(); i++) {
            Casa c = listaCasas.get(i);
            int precioCasa = calcularPrecioCasa(c);
            totalAlquileres += precioCasa;

            String textoTrastero = c.isTieneTrastero() ? "con trastero" : "sin trastero";
            String linea = "El alquiler de la casa con " + c.getHabitaciones()
                    + " habitaciones, " + c.getBanos() + " baños y "
                    + textoTrastero + " cuesta: " + precioCasa + "$ al mes";

            if (i > 0) {
                resultado += " || ";
            }
            resultado += linea;
        }

        resultado += " || Total alquileres: " + totalAlquileres + "$ al mes";
        return resultado;
    }
}