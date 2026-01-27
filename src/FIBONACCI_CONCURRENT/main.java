package FIBONACCI_CONCURRENT;

import java.util.Scanner;

public class main {

    public static void main(String[] args) throws InterruptedException {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Introdueix el nombre de fils:");
        int nombreFils = scanner.nextInt();

        //array per guardar els resultas
        int[] resultats = new int[nombreFils];
        
      //array per guardar els fils
        FilFibonacci[] fils = new FilFibonacci[nombreFils];


        //crear i iniciar els fils
        for (int i = 0; i < nombreFils; i++) {
            fils[i] = new FilFibonacci(i, resultats);
            fils[i].start();
        }

        //esperar que tots els fils acabin
        for (int i = 0; i < nombreFils; i++) {
            fils[i].join();
        }

        System.out.println("Resultats finals:");

        //imprimir els resultats
        for (int i = 0; i < nombreFils; i++) {
            System.out.println(resultats[i]);
        }
    }
}
