package numeros_pars;

public class num_pars extends Thread {

    //vector amb els numeros
    int[] vector;

    //posicions que ha de mirar el fil
    int inici;
    int fi;


     //comptador de numeros parells
    int parells;


   //constructor del fil
    public num_pars(int[] vector, int inici, int fi) {
        this.vector = vector;
        this.inici = inici;
        this.fi = fi;
        parells = 0;
    }

    //codi que executa el fil
    public void run() {

        //recorrem el tros del vector
        for (int i = inici; i < fi; i++) {

            //si el numero es parell, el comptem 
            if (vector[i] % 2 == 0) {
                parells++;
            }
        }
    }

    //retorna quants parells ha trobat el fil
    public int getParells() {
        return parells;
    }
}
