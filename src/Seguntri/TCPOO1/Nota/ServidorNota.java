package Seguntri.TCPOO1.Nota;

import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class ServidorNota {
    private static final int PUERTO = 5000;

    public static void main(String[] args) {

        LogicaNota gestor = new LogicaNota();

        try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {
            System.out.println("Servidor TCP escuchando en el puerto " + PUERTO + "...");

            try (Socket socket = serverSocket.accept();
                 ObjectInputStream entrada = new ObjectInputStream(socket.getInputStream());
                 DataOutputStream salida = new DataOutputStream(socket.getOutputStream())) {

                System.out.println("Cliente conectado.");

                @SuppressWarnings("unchecked")
                ArrayList<Asignatura> lista = (ArrayList<Asignatura>) entrada.readObject();

                int mediaPrimero = gestor.calcularMediaCurso(lista, 1);
                int mediaSegundo = gestor.calcularMediaCurso(lista, 2);
                int mediaTotal = gestor.calcularMediaTotal(lista);

                // Enviamos los resultados como enteros
                salida.writeInt(mediaPrimero);
                salida.writeInt(mediaSegundo);
                salida.writeInt(mediaTotal);

                System.out.println("Resultados enviados al cliente.");
            }
            
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error en el servidor: " + e.getMessage());
        }
    }
}