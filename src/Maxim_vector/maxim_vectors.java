package Maxim_vector;

public class maxim_vectors extends Thread {

    int[] vector;
    int inici;
    int fi;
    int maxim;

    public maxim_vectors(int[] vector, int inici, int fi) {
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

    public int getMaxim() {
        return maxim;
    }
}
