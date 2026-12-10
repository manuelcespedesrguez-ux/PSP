package Seguntri.TCPOO1.Ticket;

import java.io.*;
import java.net.*;
import java.util.ArrayList;

public class ClienteTicket {

    public static void main(String[] arg) throws IOException, ClassNotFoundException {
        String Host = "localhost";
        int Puerto = 6000;
        System.out.println("PROGRAMA CLIENTE INICIADO....");
        Socket cliente = new Socket(Host, Puerto);

        ObjectOutputStream perSal = new ObjectOutputStream(cliente.getOutputStream());
        perSal.flush();
        ObjectInputStream perEnt = new ObjectInputStream(cliente.getInputStream());

        ArrayList<Producto> carrito = Producto.generarCarritoCompra();

        System.out.println("\n--- Carrito generado en el Cliente ---");
        Producto.mostrarInfo(carrito);

        perSal.writeObject(carrito);
        perSal.flush();

        String ticketServidor = (String) perEnt.readObject();
        System.out.println("\n" + ticketServidor);

        perEnt.close();
        perSal.close();
        cliente.close();
    }
}