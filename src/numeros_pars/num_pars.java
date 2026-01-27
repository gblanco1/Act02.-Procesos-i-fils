package numeros_pars;

public class num_pars extends Thread {

    int[] vector;
    int inici;
    int fi;
    int parells;

    public num_pars(int[] vector, int inici, int fi) {
        this.vector = vector;
        this.inici = inici;
        this.fi = fi;
        parells = 0;
    }

    public void run() {
        for (int i = inici; i < fi; i++) {
            if (vector[i] % 2 == 0) {
                parells++;
            }
        }
    }

    public int getParells() {
        return parells;
    }
}
