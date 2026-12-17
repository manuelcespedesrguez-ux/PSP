package Seguntri.TCPHilos;

import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.util.Scanner;

public class Clientes {
    
     public static void main(String[] args) {
        String host = "localhost";
        int port = 6000;

        try (
            Socket client = new Socket(host, port);
            DataOutputStream flujoSalida = new DataOutputStream(client.getOutputStream());
            Scanner sc = new Scanner(System.in)
        ) {
            InetAddress i = client.getInetAddress();
            System.out.println("Conectado al servidor:");
            System.out.println("Puerto local : " + client.getLocalPort());
            System.out.println("Puerto remoto : " + client.getPort());
            System.out.println("Host remoto : " + i.getHostName());
            System.out.println("IP Host remoto : " + i.getHostAddress());
            System.out.println("----------------------------------------");

            String mensajeCliente = "";

            while (true) {
                System.out.print("Introduce cadena (* para salir): ");
                mensajeCliente = sc.nextLine();

                // Enviamos el mensaje al servidor
                flujoSalida.writeUTF(mensajeCliente);
                flujoSalida.flush();

                // Si es asterisco, salimos del bucle y cerramos
                if (mensajeCliente.equals("*")) {
                    System.out.println("Cerrando conexión...");
                    break;
                }

               
            }

        } catch (IOException e) {
            System.err.println("Error de conexión con el servidor: " + e.getMessage());
        }
    }

}
