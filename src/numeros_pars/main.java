
package numeros_pars;

import java.util.Random;
import java.util.Scanner;

public class main {

    public static void main(String[] args) throws InterruptedException {

        Scanner teclat = new Scanner(System.in);

        //demanem la vida del vector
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
        num_pars[] fils = new num_pars[filsNombre];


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
            fils[i] = new num_pars(vector, inici, fi);
            fils[i].start();

            //actulitzem l'inici per al seguent fil
            inici = fi;
        }


        //cariable per guardar el total de parells
        int totalParells = 0;

        //esperem que tots el fils acabin
        for (int i = 0; i < filsNombre; i++) {
            fils[i].join();
            totalParells += fils[i].getParells();
        }

        //mostrem el resultat final
        System.out.println("Total de números parells: " + totalParells);
    }
}
