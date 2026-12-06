import java.util.ArrayList;

public class Pilha {
    private No topo;
    private int tamanho;

    public Pilha() {
        topo = null;
        tamanho = 0;
    }

    public void push(Serie serie) {
        No novo = new No(serie);
        novo.proximo = topo;
        topo = novo;
        tamanho++;
    }

    public Serie pop() {
        if (isEmpty()) {
            return null;
        }

        Serie removida = topo.serie;
        topo = topo.proximo;
        tamanho--;

        return removida;
    }

    public Serie removerConcluida(int codigo) {
        No atual = topo;
        No anterior = null;

        while (atual != null) {
            if (atual.serie.getCodigo() == codigo) {

                if (!atual.serie.getStatus().equalsIgnoreCase("Concluída")) {
                    return null;
                }
                if (anterior == null) {
                    topo = atual.proximo;
                } else {
                    anterior.proximo = atual.proximo;
                }
                tamanho--;
                return atual.serie;
            }
            anterior = atual;
            atual = atual.proximo;
        }
        return null;
    }
    public Serie peek() {
        if (isEmpty()) {
            return null;
        }
        return topo.serie;
    }
    public boolean isEmpty() {
        return topo == null;
    }
    public int getTamanho() {
        return tamanho;
    }
    public Serie pesquisarCodigo(int codigo) {
        No atual = topo;

        while (atual != null) {
            if (atual.serie.getCodigo() == codigo) {
                return atual.serie;
            }
            atual = atual.proximo;
        }
        return null;
    }
    public Serie pesquisarNome(String nome) {
        No atual = topo;

        while (atual != null) {
            if (atual.serie.getNome().equalsIgnoreCase(nome)) {
                return atual.serie;
            }
            atual = atual.proximo;
        }
        return null;
    }
    public void listar() {
        if (isEmpty()) {
            System.out.println("Nenhuma série cadastrada.");
            return;
        }
        No atual = topo;

        while (atual != null) {
            atual.serie.exibir();
            atual = atual.proximo;
        }
    }
    public ArrayList<Serie> obterLista() {
        ArrayList<Serie> lista = new ArrayList<>();
        No atual = topo;

        while (atual != null) {
            lista.add(atual.serie);
            atual = atual.proximo;
        }
        return lista;
    }
}