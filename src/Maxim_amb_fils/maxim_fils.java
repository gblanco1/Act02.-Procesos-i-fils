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

  