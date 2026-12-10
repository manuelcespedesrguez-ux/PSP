package Seguntri.TCPOO1.Ticket;

import java.io.*;
import java.net.*;
import java.util.ArrayList;

public class ServidorTicket {

    @SuppressWarnings("unchecked")
    public static void main(String[] arg) throws IOException, ClassNotFoundException {
        int numeroPuerto = 6000;
        ServerSocket servidor = new ServerSocket(numeroPuerto);
        System.out.println("Esperando al cliente.....");
        Socket cliente = servidor.accept();

        ObjectOutputStream outObjeto = new ObjectOutputStream(cliente.getOutputStream());
        outObjeto.flush();
        ObjectInputStream inObjeto = new ObjectInputStream(cliente.getInputStream());

        ArrayList<Producto> carrito = (ArrayList<Producto>) inObjeto.readObject();

        String ticketGenerado = LogicaTicket.generarTicket(carrito);

        outObjeto.writeObject(ticketGenerado);
        outObjeto.flush();
        System.out.println("Ticket enviado al cliente.");

        outObjeto.close();
        inObjeto.close();
        cliente.close();
        servidor.close();
    }
}