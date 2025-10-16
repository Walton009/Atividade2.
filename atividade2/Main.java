import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Pessoa usuario = new Usuario("João Silva", "joao@email.com", "12345");
        Pessoa funcionario = new Funcionario("Maria Souza", "maria@email.com", "Bibliotecária");

        Material livro = new Livro("Java Básico", "2023", "Carlos Santos");
        Material revista = new Revista("Tech Today", "Setembro 2025", "Edição 78");

        Emprestimo emprestimo1 = new Emprestimo(LocalDate.of(2025, 10, 1), LocalDate.of(2025, 10, 15), usuario, livro);
        Emprestimo emprestimo2 = new Emprestimo(LocalDate.of(2025, 9, 20), LocalDate.of(2025, 10, 5), funcionario, revista);

        System.out.println("=== Empréstimo 1 ===");
        emprestimo1.exibirDetalhes();

        System.out.println("\n=== Empréstimo 2 ===");
        emprestimo2.exibirDetalhes();
    }
}
