package Atividade7;

public class Revista extends MaterialBiblioteca {
    private int edicao;

    public Revista(String titulo, int anoPublicacao, int edicao) {
        super(titulo, anoPublicacao);
        this.edicao = edicao;
    }

    public int getEdicao() {
        return this.edicao;
    }

    public void setEdicao(int edicao) {
        this.edicao = edicao;
    }

    @Override
    public int calcularPrazoEmprestimo() {
        return 7;
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("Tipo: Revista");
        super.exibirInformacoes();
        System.out.println("Edicao: " + this.edicao);
        System.out.println("Prazo de emprestimo: " + calcularPrazoEmprestimo() + " dias");
    }
}
