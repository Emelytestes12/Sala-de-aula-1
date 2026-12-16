public class Revista extends MaterialBiblioteca {
    private int edicao;

    public Revista(String titulo, int anoPublicacao, int edicao) {
        super(titulo, anoPublicacao);
        this.edicao = edicao;
    }

    @Override
    public int calcularPrazoEmprestimo() {
        return 7; // 7 dias
    }

    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Edição: " + edicao);
        System.out.println("Prazo de empréstimo: " + calcularPrazoEmprestimo() + " dias");
        System.out.println("-----------------------");
    }
}
