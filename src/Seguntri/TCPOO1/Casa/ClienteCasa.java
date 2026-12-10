package Seguntri.TCPOO1.Casa;

import java.io.*;
import java.net.*;
import java.util.ArrayList;
import java.util.Scanner;

public class ClienteCasa {

    public static void main(String[] arg) throws IOException, ClassNotFoundException {
        String Host = "localhost";
        int Puerto = 6000;
        System.out.println("PROGRAMA CLIENTE INICIADO....");
        Socket cliente = new Socket(Host, Puerto);

        // Mismo orden de apertura que en el servidor: primero out, luego in
        ObjectOutputStream perSal = new ObjectOutputStream(cliente.getOutputStream());
        perSal.flush();
        ObjectInputStream perEnt = new ObjectInputStream(cliente.getInputStream());

        Scanner sc = new Scanner(System.in);
        ArrayList<Casa> listaCasas = new ArrayList<>();

        // Pedimos exactamente 4 casas
        for (int i = 0; i < 4; i++) {
            System.out.println("\n--- Casa " + (i + 1) + " ---");

            // Usamos dowhile para comprobar que tenga mínimo una habitación y un baño
            int habitaciones;
            do {
                System.out.println("Número de habitaciones (mínimo 1): ");
                habitaciones = sc.nextInt();
                if (habitaciones < 1) {
                    System.out.println("La vivienda tiene que tener mínimo 1 habitación");
                }
            } while (habitaciones < 1);

            int banos;
            do {
                System.out.println("Número de baños (mínimo 1): ");
                banos = sc.nextInt();
                if (banos < 1) {
                    System.out.println("La vivienda tiene que tener mínimo 1 baño");
                }
            } while (banos < 1);

            System.out.print("¿Tiene trastero? (si/no): ");
            String trastero = sc.next();
            sc.nextLine(); 
            boolean respTrastero = trastero.equalsIgnoreCase("s");

            Casa c = new Casa(habitaciones, banos, respTrastero);
            listaCasas.add(c);
        }

        // Enviamos el ArrayList de 4 casas al servidor
        perSal.writeObject(listaCasas);
        perSal.flush();

        // Recibimos la respuesta calculada por el servidor
        String respuestaServidor = (String) perEnt.readObject();
        System.out.println("\n--- Respuesta del Servidor ---");
        System.out.println(respuestaServidor);

        // Cerrar recursos
        sc.close();
        perEnt.close();
        perSal.close();
        cliente.close();
    }
}