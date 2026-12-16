public class Livro extends MaterialBiblioteca {
    private String autor;
    public Livro(String titulo, int ano, String autor) { super(titulo, ano); this.autor = autor; }
    public String getAutor() { return autor; }
    @Override public int calcularPrazoEmprestimo() { return 14; }
    @Override public void exibirInformacoes() { super.exibirInformacoes(); System.out.println("Autor: " + autor); }
}
