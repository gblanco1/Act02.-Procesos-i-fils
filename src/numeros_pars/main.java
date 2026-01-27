package numeros_pars;

import java.util.Random;
import java.util.Scanner;

public class main {

    public static void main(String[] args) throws InterruptedException {

        Scanner teclat = new Scanner(System.in);

        System.out.print("Mida del vector: ");
        int mida = teclat.nextInt();

        System.out.print("Nombre de fils: ");
        int filsNombre = teclat.nextInt();

        int[] vector = new int[mida];
        Random aleatori = new Random();

        for (int i = 0; i < mida; i++) {
            vector[i] = aleatori.nextInt(100);
        }

        num_pars[] fils = new num_pars[filsNombre];

        int bloc = mida / filsNombre;
        int inici = 0;
        int fi;

        for (int i = 0; i < filsNombre; i++) {
            if (i == filsNombre - 1) {
                fi = mida;
            } else {
                fi = inici + bloc;
            }
            fils[i] = new num_pars(vector, inici, fi);
            fils[i].start();
            inici = fi;
        }

        int totalParells = 0;

        for (int i = 0; i < filsNombre; i++) {
            fils[i].join();
            totalParells += fils[i].getParells();
        }

        System.out.println("Total de números parells: " + totalParells);
    }
}
