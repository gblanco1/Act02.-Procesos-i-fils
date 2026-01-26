package Maxim_amb_fils;

import java.util.Random;
import java.util.Scanner;


class FilMaxim extends Thread {
    int[] vector;
    int inici, fi;
    int maxim;

    public FilMaxim(int[] vector, int inici, int fi) {
        this.vector = vector;
        this.inici = inici;
        this.fi = fi;
    }

    public void run() {
        maxim = vector[inici];
        for (int i = inici + 1; i < fi; i++) {
            if (vector[i] > maxim) {
                maxim = vector[i];
            }
        }
    }
}

public class maxim_fils {
    public static void main(String[] args) throws InterruptedException {
        Scanner teclat = new Scanner(System.in);
        Random aleatori = new Random();

        System.out.print("Tamany del vector: ");
        int tamany = teclat.nextInt();

        System.out.print("Nombre de fils: ");
        int numFils = teclat.nextInt();

        int[] vector = new int[tamany];
        for (int i = 0; i < tamany; i++) {
            vector[i] = aleatori.nextInt(100);
        }
        
        FilMaxim[] fils = new FilMaxim[numFils];
        int bloc = tamany / numFils;

        
        for (int i = 0; i < numFils; i++) {
            int inici = i * bloc;
            int fi = inici + bloc;
            fils[i] = new FilMaxim(vector, inici, fi);
            fils[i].start();
        }

     
        int maximFinal = 0;
        for (int i = 0; i < numFils; i++) {
            fils[i].join();
            if (fils[i].maxim > maximFinal) {
                maximFinal = fils[i].maxim;
            }
        }

        System.out.println("Valor màxim del vector: " + maximFinal);
    }
}

       