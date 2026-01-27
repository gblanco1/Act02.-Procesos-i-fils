package Maxim_vector;

public class maxim_vectors extends Thread {

    int[] vector;
    int inici;
    int fi;
    int maxim;

    
//constructor del fil
    public maxim_vectors(int[] vector, int inici, int fi) {
        this.vector = vector;
        this.inici = inici;
        this.fi = fi;
    }


    //codi que executa el fil
    public void run() {

        //inicialitza el maxim amb el primer valor
        maxim = vector[inici];

        //recorrem el tros del vector
        for (int i = inici + 1; i < fi; i++) {

            //quant trobem el tros del vector mes gran, el guardem
            if (vector[i] > maxim) {
                maxim = vector[i];
            }
        }
    }
//retorne el valor maxim trobat pel fil
    public int getMaxim() {
        return maxim;
    }
}
