package Maxim_vector;

import java.util.Random;
import java.util.Scanner;

public class main {

    public static void main(String[] args) throws InterruptedException {

        Scanner teclat = new Scanner(System.in);

        //demanem la mida del vector
        System.out.print("Mida del vector: ");
        int mida = teclat.nextInt();


        //demanem el nombre de fils
        System.out.print("Nombre de fils: ");
        int filsNombre = teclat.nextInt();


        //creem el vector
        int[] vector = new int[mida];
        Random aleatori = new Random();


        //omplim el vector amb numeros aleatoris
        for (int i = 0; i < mida; i++) {
            vector[i] = aleatori.nextInt(100);
        }


        //creem l'array de fils
        maxim_vectors[] fils = new maxim_vectors[filsNombre];

        //calculem quantes posicions tindra cada fil
        int bloc = mida / filsNombre;
        int inici = 0;
        int fi;

        //creem i iniciem els fils
        for (int i = 0; i < filsNombre; i++) {

            //l'ultim fil agafa fins al final del vector
            if (i == filsNombre - 1) {
                fi = mida;
            } else {
                fi = inici + bloc;
            }
            fils[i] = new maxim_vectors(vector, inici, fi);
            fils[i].start();

            //actualitzem l'inici per al seguent fil
            inici = fi;
        }

        //variable per trobar el maxim total
        int maximTotal = Integer.MIN_VALUE;
        int filMaxim = -1;

        //esperem a que tots els fils acabin
        for (int i = 0; i < filsNombre; i++) {
            fils[i].join();

            //comprobem quin fil te el maxim mes gran
            if (fils[i].getMaxim() > maximTotal) {
                maximTotal = fils[i].getMaxim();
                filMaxim = i;
            }
        }

        //mostrem el resultat final per comada
        System.out.println("Maxim: " + maximTotal + " trobat pel fil " + filMaxim);
    }
}
