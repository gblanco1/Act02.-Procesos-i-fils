package Maxim_vector;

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

        maxim_vectors[] fils = new maxim_vectors[filsNombre];

        int bloc = mida / filsNombre;
        int inici = 0;
        int fi;

        for (int i = 0; i < filsNombre; i++) {
            if (i == filsNombre - 1) {
                fi = mida;
            } else {
                fi = inici + bloc;
            }
            fils[i] = new maxim_vectors(vector, inici, fi);
            fils[i].start();
            inici = fi;
        }

        int maximTotal = Integer.MIN_VALUE;
        int filMaxim = -1;

        for (int i = 0; i < filsNombre; i++) {
            fils[i].join();
            if (fils[i].getMaxim() > maximTotal) {
                maximTotal = fils[i].getMaxim();
                filMaxim = i;
            }
        }

        System.out.println("Maxim: " + maximTotal + " trobat pel fil " + filMaxim);
    }
}
