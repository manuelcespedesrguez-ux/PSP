package Seguntri.TCPHilos;

import java.io.DataInputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    
     public static void main(String[] args) {
        int puerto = 6000;
        
        try (ServerSocket servidor = new ServerSocket(puerto)) {
            System.out.println("Servidor iniciado en el puerto " + puerto + ". Esperando clientes...");
            
            while (true) {
                // Espera a que se conecte un cliente
                Socket cliente = servidor.accept();
                System.out.println("Nuevo cliente conectado desde: " + cliente.getInetAddress() + ":" + cliente.getPort());
                
                // Crea y arranca un hilo independiente para atender a este cliente
                HiloServidor hilo = new HiloServidor(cliente);
                hilo.start();
            }
        } catch (IOException e) {
            System.err.println("Error en el servidor: " + e.getMessage());
            e.printStackTrace();
        }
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