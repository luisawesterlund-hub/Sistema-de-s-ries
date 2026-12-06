import java.util.ArrayList;

public class MergeSort {
    public static void ordenar(ArrayList<Serie> lista) {
        if (lista == null || lista.size() < 2) {
            return;
        }
        ordenar(lista, 0, lista.size() - 1);
    }
    private static void ordenar(ArrayList<Serie> lista, int inicio, int fim) {
        if (inicio >= fim) {
            return;
        }
        int meio = (inicio + fim) / 2;
        ordenar(lista, inicio, meio);
        ordenar(lista, meio + 1, fim);

        intercalar(lista, inicio, meio, fim);
    }
    private static void intercalar(ArrayList<Serie> lista,
                                   int inicio, int meio, int fim) {
        ArrayList<Serie> auxiliar = new ArrayList<>();
        int i = inicio;
        int j = meio + 1;

        while (i <= meio && j <= fim) {
            if (pesoPrioridade(lista.get(i).getPrioridade())
                    >= pesoPrioridade(lista.get(j).getPrioridade())) {
                auxiliar.add(lista.get(i));
                i++;

            } else {
                auxiliar.add(lista.get(j));
                j++;
            }
        }
        while (i <= meio) {
            auxiliar.add(lista.get(i));
            i++;
        }
        while (j <= fim) {
            auxiliar.add(lista.get(j));
            j++;
        }
        for (int k = 0; k < auxiliar.size(); k++) {
            lista.set(inicio + k, auxiliar.get(k));
        }
    }
    private static int pesoPrioridade(String prioridade) {

        if (prioridade.equalsIgnoreCase("Alta")) {
            return 3;
        }
        if (prioridade.equalsIgnoreCase("Média")) {
            return 2;
        }
        return 1;
    }
}