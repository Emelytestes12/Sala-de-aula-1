//Atividade 7 — Sistema de Biblioteca

class MaterialBiblioteca {
    private String titulo;
    private int anoPublicacao;

    public MaterialBiblioteca(String titulo, int anoPublicacao) {
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
    }

    public int calcularPrazoEmprestimo() {
        return 0; // sem prazo definido na superclasse
    }

    public void exibirInformacoes() {
        System.out.println("Título: " + titulo);
        System.out.println("Ano de publicação: " + anoPublicacao);
        System.out.println("Prazo de empréstimo: " + calcularPrazoEmprestimo() + " dias");
    }
}

class Livro extends MaterialBiblioteca {
    private String autor;

    public Livro(String titulo, int anoPublicacao, String autor) {
        super(titulo, anoPublicacao);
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
        System.out.println("Autor: " + autor);
        System.out.println("-----------------------");
    }
}

class Revista extends MaterialBiblioteca {
    private int edicao;

    public Revista(String titulo, int anoPublicacao, int edicao) {
        super(titulo, anoPublicacao);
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
        System.out.println("Edição: " + edicao);
        System.out.println("-----------------------");
    }
}

public class Atividade7 {
    public static void main(String[] args) {
        Livro livro1 = new Livro("Dom Casmurro", 1899, "Machado de Assis");
        Livro livro2 = new Livro("1984", 1949, "George Orwell");
        Revista revista1 = new Revista("Superinteressante", 2024, 450);
        Revista revista2 = new Revista("Veja", 2025, 2900);

        livro1.exibirInformacoes();
        livro2.exibirInformacoes();
        revista1.exibirInformacoes();
        revista2.exibirInformacoes();
    }
}