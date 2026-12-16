package Atividade7;

public class Livro extends MaterialBiblioteca {
    private String autor;

    public Livro(String titulo, int anoPublicacao, String autor) {
        super(titulo, anoPublicacao);
        this.autor = autor;
    }

    public String getAutor() {
        return this.autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    @Override
    public int calcularPrazoEmprestimo() {
        return 14;
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("Tipo: Livro");
        super.exibirInformacoes();
        System.out.println("Autor: " + this.autor);
        System.out.println("Prazo de emprestimo: " + calcularPrazoEmprestimo() + " dias");
    }
}
