package Seguntri.TCPOO1.Casa;

import java.io.*;
import java.net.*;
import java.util.ArrayList;

public class ServidorCasa {

    @SuppressWarnings("unchecked")
    public static void main(String[] arg) throws IOException, ClassNotFoundException {
        int numeroPuerto = 6000;
        ServerSocket servidor = new ServerSocket(numeroPuerto);
        System.out.println("Esperando al cliente.....");
        Socket cliente = servidor.accept();

        ObjectOutputStream outObjeto = new ObjectOutputStream(cliente.getOutputStream());
        outObjeto.flush();
        ObjectInputStream inObjeto = new ObjectInputStream(cliente.getInputStream());

        ArrayList<Casa> listaCasas = (ArrayList<Casa>) inObjeto.readObject();

        String respuesta = LogicaCasa.generarValoracion(listaCasas);

        outObjeto.writeObject(respuesta);
        outObjeto.flush();
        System.out.println("Valoración enviada al cliente.");

        outObjeto.close();
        inObjeto.close();
        cliente.close();
        servidor.close();
    }
}