package Seguntri.TCPHilos;

import java.io.DataInputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;

public class Servidor {
    
      public static void main(String[] args) throws IOException {
        int port = 6000;

        try (ServerSocket servidor = new ServerSocket(port)) {
            // Si pasan 30 segundos sin nuevas conexiones, accept() salta por timeout ESTE METODO lo vimos en teoria
            servidor.setSoTimeout(30_000);
            System.out.println("Servidor iniciado en el puerto " + port + "...");

            boolean activo = true;
            while (activo) {
                try {
                    Socket cliente = servidor.accept();
                    HiloServidor hilo = new HiloServidor(cliente);
                    hilo.start();
                } catch (SocketTimeoutException e) {
                    System.out.println("Tiempo de espera agotado sin nuevos clientes. Cerrando servidor...");
                    activo = false;
                }
            }
        }
        System.out.println("Servidor cerrado correctamente.");
    }
}

// Clase que gestiona la comunicación con un único cliente en su propio hilo
class HiloServidor extends Thread {
    
    private Socket socket;

    public HiloServidor(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (
            DataInputStream flujoEntrada = new DataInputStream(socket.getInputStream());
        ) {
            String cadena = "";
            
            while (true) {
                // Lee la cadena enviada por el cliente
                cadena = flujoEntrada.readUTF();
                System.out.println("[Cliente " + socket.getPort() + "] envía: " + ecoUpperCase(cadena));
                
                // Si el cliente envía un asterisco, cerramos la comunicación
                if (cadena.equals("*")) {
                    System.out.println("Fin de conexión con el cliente " + socket.getPort());
                    break;
                }
                
            }
            
            socket.close();
        } catch (IOException e) {
            System.out.println("El cliente " + socket.getPort() + " se desconectó abruptamente.");
        }

    }
       public static String ecoUpperCase( String mensaje ) {
            return mensaje.toUpperCase();
        }
}