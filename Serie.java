import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Serie {
    private int codigo;
    private String nome;
    private String genero;
    private int temporadas;
    private int ano;
    private Double nota;
    private String status;
    private LocalDate dataCadastro;
    private String prioridade;

    public Serie(int codigo, String nome, String genero, int temporadas,
                 int ano, Double nota, String status,
                 String prioridade) {
        this.codigo = codigo;
        this.nome = nome;
        this.genero = genero;
        this.temporadas = temporadas;
        this.ano = ano;
        this.nota = nota;
        this.status = status;
        this.prioridade = prioridade;
        this.dataCadastro = LocalDate.now();
    }
    public int getCodigo() {
        return codigo;
    }
    public String getNome() {
        return nome;
    }
    public String getStatus() {
        return status;
    }
    public String getPrioridade() {
        return prioridade;
    }
    public void exibir() {
        DateTimeFormatter formato =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

        String avaliacao;

        if (nota == null) {
            avaliacao = "Ainda não avaliada";
        } else {
            avaliacao = String.format("%.1f", nota);
        }
        System.out.printf(
            "Código: %d | Série: %s | Gênero: %s | Temporadas: %d | Ano: %d | Nota: %s | Status: %s | Cadastro: %s | Prioridade: %s%n",
            codigo, nome, genero, temporadas, ano, avaliacao,
            status, dataCadastro.format(formato), prioridade
        );
    }
}