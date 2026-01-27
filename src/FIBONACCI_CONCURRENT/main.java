package FIBONACCI_CONCURRENT;

import java.util.Scanner;

public class main {

    public static void main(String[] args) throws InterruptedException {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Introdueix el nombre de fils:");
        int nombreFils = scanner.nextInt();

        int[] resultats = new int[nombreFils];
        FilFibonacci[] fils = new FilFibonacci[nombreFils];


        // Crear i iniciar els fils
        for (int i = 0; i < nombreFils; i++) {
            fils[i] = new FilFibonacci(i, resultats);
            fils[i].start();
        }

        // Esperar que tots els fils acabin
        for (int i = 0; i < nombreFils; i++) {
            fils[i].join();
        }

        System.out.println("Resultats finals:");

        // Mostrar els resultats en ordre creixent d’índex
        for (int i = 0; i < nombreFils; i++) {
            System.out.println(resultats[i]);
        }
    }
}
