public class Main {
    public static void main(String[] args) {
        ListaClientes lista = new ListaClientes();
        lista.adicionar("Whandeson");
        lista.adicionar("Walter");
        lista.adicionar("David");

        System.out.println("Clientes cadastrados:");
        lista.mostrar();

        lista.remover();
        System.out.println("\nApós remover um cliente:");
        lista.mostrar();

        ListaNumeros numeros = new ListaNumeros();
        numeros.adicionar(5);
        numeros.adicionar(12);
        numeros.adicionar(25);
        numeros.adicionar(7);
        numeros.adicionar(30);

        System.out.println("\nQuantidade de números maiores que 10: " + numeros.contarMaioresQue10());

        SomatorioNumeros somatorio = new SomatorioNumeros();
        System.out.println("Somatório dos maiores e menores que 10: " + somatorio.somatorioMaioresMenores10(numeros));

        ContarPares contador = new ContarPares();
        System.out.println("Quantidade de números pares: " + contador.contarPares(numeros));
    }
}
