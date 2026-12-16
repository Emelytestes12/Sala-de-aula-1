public class Atividade7 {

    public static void main(String[] args) {

        Livro livro1 = new Livro("Dom Casmurro", 1899, "Machado de Assis");
        Livro livro2 = new Livro("O Hobbit", 1937, "J.R.R. Tolkien");

        Revista revista1 = new Revista("Veja", 2024, 1500);
        Revista revista2 = new Revista("Superinteressante", 2023, 320);

        livro1.exibirInformacoes();
        System.out.println();

        livro2.exibirInformacoes();
        System.out.println();

        revista1.exibirInformacoes();
        System.out.println();

        revista2.exibirInformacoes();

    }
}

class MaterialBiblioteca {

    private String titulo;
    private int anoPublicacao;

    public MaterialBiblioteca(String titulo, int anoPublicacao) {
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
    }

    public void exibirInformacoes() {
        System.out.println("Titulo: " + titulo);
        System.out.println("Ano de publicacao: " + anoPublicacao);
        System.out.println("Prazo de emprestimo: " + calcularPrazoEmprestimo() + " dias");
    }

    public int calcularPrazoEmprestimo() {
        return 0;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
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
        System.out.println("=== LIVRO ===");
        super.exibirInformacoes();
        System.out.println("Autor: " + autor);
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
        System.out.println("=== REVISTA ===");
        super.exibirInformacoes();
        System.out.println("Edicao: " + edicao);
    }
}