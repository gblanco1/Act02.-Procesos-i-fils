package Sumes_Parcials;

import java.util.Scanner;


public class main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // comprovar el numero de fils declarat als arguments
        System.out.print("Introdueix el nombre de fils: ");
        int numFils;

        //convertir el argument de la consola a un int per a sapiguer el numero de fil
        try {
            numFils = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Has d'introduir un número enter vàlid.");
            sc.close();
            return;
        }

        if (numFils <= 0) {
            System.out.println("El nombre de fils ha de ser major que 0.");
            sc.close();
            return;
        }

        // guardar els fils totals amb un array
        FilSuma[] fils = new FilSuma[numFils];

        //fer i arrancar els fils
        for (int i = 0; i < numFils; i++) {
            fils[i] = new FilSuma(i);
            fils[i].start();
        }

        // esperar a que els fils acabin
        for (int i = 0; i < numFils; i++) {
            try {
                fils[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        //mostrar els resultatas
        for (int i = 0; i < numFils; i++) {
            System.out.println("Fil " + i + " -> Suma = " + fils[i].getResultat());
        }
    }
}
