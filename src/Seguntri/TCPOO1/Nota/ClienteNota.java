package Seguntri.TCPOO1.Nota;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;

public class ClienteNota {
    
    private static final String HOST = "localhost";
    private static final int PUERTO = 5000;

    public static void main(String[] args) {
        Estudiante ui = new Estudiante();
        
        ArrayList<Asignatura> asignaturas = ui.cargarAsignaturasDAM();
        ui.pedirNotasUsuario(asignaturas);

        try (Socket socket = new Socket(HOST, PUERTO);
             ObjectOutputStream salida = new ObjectOutputStream(socket.getOutputStream());
             DataInputStream entrada = new DataInputStream(socket.getInputStream())) {

            salida.writeObject(asignaturas);
            salida.flush();

            double mediaPrimero = entrada.readDouble();
            double mediaSegundo = entrada.readDouble();
            double mediaTotal = entrada.readDouble();

            // Mostramos los resultados
            ui.mostrarResultados(mediaPrimero, mediaSegundo, mediaTotal);

        } catch (IOException e) {
            System.err.println("Error de comunicación con el servidor: " + e.getMessage());
        } finally {
            ui.cerrar();
        }
    }
}