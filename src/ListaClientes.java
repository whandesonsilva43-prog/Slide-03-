class NoCliente {
    String nome;
    NoCliente proximo;

    NoCliente(String nome) {
        this.nome = nome;
        this.proximo = null;
    }
}

public class ListaClientes {
    private NoCliente inicio, fim;

    public void adicionar(String nome) {
        NoCliente novo = new NoCliente(nome);
        if (fim == null) {
            inicio = fim = novo;
        } else {
            fim.proximo = novo;
            fim = novo;
        }
    }

    public void remover() {
        if (inicio == null) {
            System.out.println("Lista vazia!");
        } else {
            inicio = inicio.proximo;
            if (inicio == null) fim = null;
        }
    }

    public void mostrar() {
        NoCliente atual = inicio;
        while (atual != null) {
            System.out.println(atual.nome);
            atual = atual.proximo;
        }
    }
}
