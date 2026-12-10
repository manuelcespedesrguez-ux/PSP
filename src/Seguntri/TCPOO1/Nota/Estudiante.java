package Seguntri.TCPOO1.Nota;

import java.util.ArrayList;
import java.util.Scanner;

public class Estudiante {
    
    private Scanner sc;

    public Estudiante() {
        this.sc = new Scanner(System.in);
    }

    public ArrayList<Asignatura> cargarAsignaturasDAM() {
        ArrayList<Asignatura> lista = new ArrayList<>();

        // Currículo de 1º de la Xunta de Galicia
        lista.add(new Asignatura("Bases de datos", 1));
        lista.add(new Asignatura("Contornos de desenvolvemento", 1));
        lista.add(new Asignatura("Linguaxes de marcas e sistemas de xestión de información", 1));
        lista.add(new Asignatura("Programación", 1));
        lista.add(new Asignatura("Sistemas informáticos", 1));
        lista.add(new Asignatura("Sostenibilidad", 1));
        lista.add(new Asignatura("Itinerario persoal para a empregabilidade I", 1));
        lista.add(new Asignatura("Inglés", 1));

        // Currículo de 2º de la Xunta de Galicia 
        lista.add(new Asignatura("Acceso a datos", 2));
        lista.add(new Asignatura("Afondamento", 2));
        lista.add(new Asignatura("Desenvolvemento de interfaces", 2));
        lista.add(new Asignatura("Programación de servizos e procesos", 2));
        lista.add(new Asignatura("Programación multimedia e dispositivos móbiles", 2));
        lista.add(new Asignatura("Sistemas de xestión empresarial", 2));
        lista.add(new Asignatura("Itinerario persoal para a empregabilidade II", 2));
        lista.add(new Asignatura("Inglés", 2));

        return lista;
    }

    public void pedirNotasUsuario(ArrayList<Asignatura> asignaturas) {
        System.out.println("=== NOTAS DAM ===");
        for (Asignatura asig : asignaturas) {
            boolean notaValida = false;
            while (!notaValida) {
                System.out.print("Nota de " + asig.getNombre() + " (" + asig.getCurso() + "º): ");
                if (sc.hasNextDouble()) {
                    double valor = sc.nextDouble();
                    if (asig.setNota(valor)) {
                        notaValida = true;
                    } else {
                        System.out.println("Error: la nota debe estar entre 0 e 10.");
                    }
                } else {
                    System.out.println("Error: Introduce un número válido.");
                    sc.next();
                }
            }
        }
    }

    public void mostrarResultados(double media1, double media2, double mediaTotal) {
        System.out.println("\n=== CERTIFICADO DE NOTAS DAM ===");
        System.out.printf("Media de 1º curso: %.2f%n", media1);
        System.out.printf("Media de 2º curso: %.2f%n", media2);
        System.out.printf("Media total:       %.2f%n", mediaTotal);
    }

    public void cerrar() {
        sc.close();
    }
}