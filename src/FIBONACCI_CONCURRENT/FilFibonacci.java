package FIBONACCI_CONCURRENT;

public class FilFibonacci extends Thread {

    private int index;
    private int[] resultats;

    public FilFibonacci(int index, int[] resultats) {
        this.index = index;
        this.resultats = resultats;
    }

    @Override
    public void run() {
        int valor = calcularFibonacci(index);
        resultats[index] = valor;
    }

    private int calcularFibonacci(int numero) {
        if (numero < 2) {
            return numero;
        }
        //fer el return del numero anterior + del numero de dos posicions anteriors
        return calcularFibonacci(numero - 1) + calcularFibonacci(numero - 2);
    }
}
