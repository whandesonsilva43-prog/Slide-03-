public class ListaNumeros {
    private int[] numeros = new int[100];
    private int tamanho = 0;

    public void adicionar(int num) {
        if (tamanho < numeros.length) {
            numeros[tamanho++] = num;
        }
    }

    public int getTamanho() {
        return tamanho;
    }

    public int getNumero(int i) {
        return numeros[i];
    }

    public int contarMaioresQue10() {
        int cont = 0;
        for (int i = 0; i < tamanho; i++) {
            if (numeros[i] > 10) cont++;
        }
        return cont;
    }
}
