public class SomatorioNumeros {
    public int somatorioMaioresMenores10(ListaNumeros lista) {
        int soma = 0;
        for (int i = 0; i < lista.getTamanho(); i++) {
            int num = lista.getNumero(i);
            if (num > 10 || num < 10) { 
                soma += num;
            }
        }
        return soma;
    }
}
