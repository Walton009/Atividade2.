import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Emprestimo {
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;
    private Pessoa pessoa;
    private Material material;

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Emprestimo(LocalDate dataEmprestimo, LocalDate dataDevolucao, Pessoa pessoa, Material material) {
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucao = dataDevolucao;
        this.pessoa = pessoa;
        this.material = material;
    }

    public void exibirDetalhes() {
        System.out.println("Data do Empréstimo: " + dataEmprestimo.format(formatter));
        System.out.println("Data da Devolução: " + dataDevolucao.format(formatter));
        System.out.println("Pessoa vinculada:");
        pessoa.exibirInfor();
        System.out.println("Material vinculado:");
        material.descricao();
    }
}
