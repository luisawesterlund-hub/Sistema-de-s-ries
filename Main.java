import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        GerenciadorSeries gerenciador = new GerenciadorSeries();
        int opcao;

        do {
            System.out.println("\n SISTEMA DE GERENCIAMENTO DE SÉRIES \n");
            System.out.println("1 - Cadastrar série");
            System.out.println("2 - Remover série concluída");
            System.out.println("3 - Consultar última série cadastrada");
            System.out.println("4 - Listar todas as séries");
            System.out.println("5 - Pesquisar série pelo nome");
            System.out.println("6 - Ordenar séries por prioridade (Merge Sort)");
            System.out.println("0 - Sair");
            
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(entrada.nextLine().trim());

            } catch (NumberFormatException e) {
                opcao = -1;
            }
            switch (opcao) {
                case 1:
                    gerenciador.cadastrar(entrada);
                    break;

                case 2:
                    gerenciador.remover(entrada);
                    break;

                case 3:
                    gerenciador.consultarUltima();
                    break;

                case 4:
                    gerenciador.listar();
                    break;

                case 5:
                    gerenciador.pesquisar(entrada);
                    break;

                case 6:
                    gerenciador.ordenar();
                    break;

                case 0:
                    System.out.println("Encerrando o sistema. Até mais!");
                    break;

                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }

        } while (opcao != 0);

        entrada.close();
    }
}