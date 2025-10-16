public class Revista extends Material {
    private String edicao;

    public Revista(String titulo, String publicacao, String edicao) {
        super(titulo, publicacao);
        this.edicao = edicao;
    }

    @Override
    public void descricao() {
        System.out.println("Título: " + titulo);
        System.out.println("Publicação: " + publicacao);
        System.out.println("Edição: " + edicao);
    }
}
