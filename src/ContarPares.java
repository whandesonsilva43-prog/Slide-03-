public class ContarPares {
    public int contarPares(ListaNumeros lista) {
        int cont = 0;
        for (int i = 0; i < lista.getTamanho(); i++) {
            if (lista.getNumero(i) % 2 == 0) {
                cont++;
            }
        }
        return cont;
    }
}
