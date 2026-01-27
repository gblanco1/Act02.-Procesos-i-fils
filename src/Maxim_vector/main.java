package Maxim_vector;

import java.util.Random;
import java.util.Scanner;

public class main {

    public static void main(String[] args) throws InterruptedException {

        Scanner teclat = new Scanner(System.in);

        System.out.print("Introdueix la mida del vector: ");
        int midaVector = teclat.nextInt();

        System.out.print("Introdueix el nombre de fils: ");
        int nombreFils = teclat.nextInt();

        int[] vectorNombres = new int[midaVector];
        Random generadorAleatori = new Random();

        for (int i = 0; i < midaVector; i++) {
            vectorNombres[i] = generadorAleatori.nextInt(100);
        }

        maxim_vectors[] fils = new maxim_vectors[nombreFils];
        int midaBloc = midaVector / nombreFils;
        int inici = 0;

        for (int i = 0; i < nombreFils; i++) {
            int fi = (i == nombreFils - 1) ? midaVector : inici + midaBloc;
            fils[i] = new maxim_vectors(vectorNombres, inici, fi);
            fils[i].start();
            inici = fi;
        }

        int valorMaximTotal = Integer.MIN_VALUE;
        int filMaxim = -1;

        for (int i = 0; i < nombreFils; i++) {
            fils[i].join();
            if (fils[i].getValorMaxim() > valorMaximTotal) {
                valorMaximTotal = fils[i].getValorMaxim();
                filMaxim = i;
            }
        }

        System.out.println("El valor màxim és: " + valorMaximTotal + " trobat pel fil " + filMaxim);
    }
}
