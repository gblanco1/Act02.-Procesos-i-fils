package Sumes_Parcials;

import java.util.Scanner;

/**
 * 
 * Clase fil que pideix un numero i fa la suma de (1 fins a N)
 */
public class FilSuma extends Thread {

    private int index;
    private int resultat;

    public FilSuma(int index) {
        this.index = index;
    }

    @Override
    public void run() {
        Scanner sc = new Scanner(System.in);

        // Cada fil demana el seu numero
        System.out.println("Fil " + index + " - Introdueix un numero N: ");
        int n = sc.nextInt();

        // Fer la suma
        resultat = 0;
        for (int i = 1; i <= n; i++) {
            resultat += i;
        }
    }

    // fer el return al resultat fill
    public int getResultat() {
        return resultat;
    }
}

