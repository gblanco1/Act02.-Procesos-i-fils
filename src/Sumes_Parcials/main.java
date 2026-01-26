package Sumes_Parcials;

/**
 * Programa principal per a calcular sumes parcials amb fils
 */
public class main {

    public static void main(String[] args) {

        // comprovar el numero de fils declarat als arguments
        if (args.length != 1) {
            System.out.println("Ús: java main <numero_fils>");
            return;
        }

        //convertir el argument de la consola a un int per a sapiguer el numero de fil
        int numFils = Integer.parseInt(args[0]);

        // guardar els fils totals amb un array
        FilSuma[] fils = new FilSuma[numFils];

        //fer i arrancar els fils
        for (int i = 0; i < numFils; i++) {
            fils[i] = new FilSuma(i);
            fils[i].start();
        }

        // esperar a que els fils acabin
        for (int i = 0; i < numFils; i++) {
            try {
                fils[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        //mostrar els resultatas
        for (int i = 0; i < numFils; i++) {
            System.out.println("Fil " + i + " -> Suma = " + fils[i].getResultat());
        }
    }
}
