import java.util.ArrayList;
import java.util.Scanner;

public class GerenciadorSeries {

    private Pilha pilha = new Pilha();
    public void cadastrar(Scanner entrada) {

        System.out.println("\n--- CADASTRAR SÉRIE ---");
        int codigo = lerInteiro(entrada, "Código: ");

        if (codigo <= 0) {
            System.out.println("O código deve ser positivo.");
            return;
        }
        if (pilha.pesquisarCodigo(codigo) != null) {
            System.out.println("Já existe uma série com esse código.");
            return;
        }

        System.out.print("Nome: ");
        String nome = entrada.nextLine().trim();

        if (nome.isEmpty() || pilha.pesquisarNome(nome) != null) {
            System.out.println("Nome inválido ou já cadastrado.");
            return;
        }

        System.out.print("Gênero: ");
        String genero = entrada.nextLine().trim();

        if (genero.isEmpty()) {
            System.out.println("O gênero não pode ficar vazio.");
            return;
        }
        int temporadas = lerInteiro(
            entrada, "Quantidade de temporadas: "
        );
        int ano = lerInteiro(
            entrada, "Ano de lançamento: "
        );
        if (temporadas <= 0 || ano <= 0) {
            System.out.println("Confira os valores informados.");
            return;
        }
        System.out.println(
            "Prioridade: 1 - Alta | 2 - Média | 3 - Baixa"
        );

        int opcaoPrioridade = lerInteiro(entrada, "Escolha: ");
        String prioridade;

        switch (opcaoPrioridade) {
            case 1:
                prioridade = "Alta";
                break;

            case 2:
                prioridade = "Média";
                break;

            case 3:
                prioridade = "Baixa";
                break;

            default:
                System.out.println("Prioridade inválida.");
                return;
        }
        System.out.println(
            "Status: 1 - Assistindo | 2 - Concluída | 3 - Quero assistir"
        );
        
        int opcaoStatus = lerInteiro(entrada, "Escolha: ");
        String status;

        switch (opcaoStatus) {
            case 1:
                status = "Assistindo";
                break;

            case 2:
                status = "Concluída";
                break;

            case 3:
                status = "Quero assistir";
                break;

            default:
                System.out.println("Status inválido.");
                return;
        }
        Double nota = null;

        if (status.equals("Concluída")) {
            System.out.println("\nA série foi concluída!");
            nota = lerDouble(entrada, "Dê uma nota de 0 a 10: ");

            if (nota < 0 || nota > 10) {
                System.out.println("A nota deve estar entre 0 e 10.");
                return;
            }
        }
        Serie serie = new Serie(
            codigo,
            nome,
            genero,
            temporadas,
            ano,
            nota,
            status,
            prioridade
        );
        pilha.push(serie);

        System.out.println("Série cadastrada com sucesso!");
    }
    public void remover(Scanner entrada) {

        if (pilha.isEmpty()) {
            System.out.println("Não há séries cadastradas.");
            return;
        }
        int codigo = lerInteiro(
            entrada,
            "Código da série concluída que deseja remover: "
        );
        Serie removida = pilha.removerConcluida(codigo);

        if (removida == null) {
            Serie encontrada = pilha.pesquisarCodigo(codigo);

            if (encontrada == null) {
                System.out.println("Não existe série com esse código.");
            } else {
                System.out.println(
                    "A série não está marcada como Concluída e não pode ser removida."
                );
            }
        } else {
            System.out.println("Série concluída removida com sucesso:");
            removida.exibir();
        }
    }
    public void consultarUltima() {
        Serie serie = pilha.peek();

        if (serie == null) {
            System.out.println("A pilha está vazia.");
        } else {
            System.out.println("Última série cadastrada:");
            serie.exibir();
        }
    }
    public void listar() {
        System.out.println(
            "\n--- SÉRIES CADASTRADAS (TOPO PARA BASE) ---"
        );
        pilha.listar();
    }
    public void pesquisar(Scanner entrada) {
        System.out.print("Digite o nome da série: ");
        String nome = entrada.nextLine().trim();
        Serie serie = pilha.pesquisarNome(nome);

        if (serie == null) {
            System.out.println("Série não encontrada.");
        } else {
            serie.exibir();
        }
    }
    public void ordenar() {
        ArrayList<Serie> listaOrdenada = pilha.obterLista();

        if (listaOrdenada.isEmpty()) {
            System.out.println("Não há séries para ordenar.");
            return;
        }
        MergeSort.ordenar(listaOrdenada);

        System.out.println(
            "\n--- SÉRIES POR PRIORIDADE (ALTA PARA BAIXA) ---"
        );
        for (Serie serie : listaOrdenada) {
            serie.exibir();
        }
        System.out.println("\nA pilha original não foi modificada.");
    }
    private int lerInteiro(Scanner entrada, String mensagem) {
        while (true) {
            System.out.print(mensagem);

            try {
                return Integer.parseInt(
                    entrada.nextLine().trim()
                );

            } catch (NumberFormatException e) {
                System.out.println(
                    "Digite um número inteiro válido."
                );
            }
        }
    }
    private double lerDouble(Scanner entrada, String mensagem) {
        while (true) {
            System.out.print(mensagem);

            try {
                return Double.parseDouble(
                    entrada.nextLine().trim().replace(",", ".")
                );

            } catch (NumberFormatException e) {
                System.out.println(
                    "Digite uma nota válida. Exemplo: 8,5"
                );
            }
        }
    }
}