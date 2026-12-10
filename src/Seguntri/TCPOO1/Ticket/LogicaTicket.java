package Seguntri.TCPOO1.Ticket;

import java.util.ArrayList;

public class LogicaTicket {

    private static final double IVA = 0.21; 

    public static String generarTicket(ArrayList<Producto> carrito) {
        double subtotal = 0;
        StringBuilder ticket = new StringBuilder();

        ticket.append("========== TICKET DE COMPRA ==========\n");
        for (Producto p : carrito) {
            double totalLinea = p.getPrecio() * p.getUnidades();
            subtotal += totalLinea;
            ticket.append(String.format("- %-15s x%d (%.2f $/ud) = %.2f $\n",
                    p.getNombre(), p.getUnidades(), p.getPrecio(), totalLinea));
        }

        double importeIva = subtotal * IVA;
        double totalConIva = subtotal + importeIva;

        ticket.append("--------------------------------------\n");
        ticket.append(String.format("Subtotal:      %.2f $\n", subtotal));
        ticket.append(String.format("IVA (21%%):     %.2f $\n", importeIva));
        ticket.append(String.format("TOTAL A PAGAR: %.2f $\n", totalConIva));
        ticket.append("======================================");

        return ticket.toString();
    }
}