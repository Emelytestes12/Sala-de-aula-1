package atividade07;

public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro("O pequeno príncipe", 1943, "Antoine de Saint-Exupéry");
        Livro livro2 = new Livro("O Hobbit", 1937, "J. R. R. Tolkien");

        Revista revista1 = new Revista("Ciência Hoje", 2024, 120);
        Revista revista2 = new Revista("Mundo dos Livros", 2025, 45);

        livro1.exibirInformacoes();

        System.out.println();

        livro2.exibirInformacoes();

        System.out.println();

        revista1.exibirInformacoes();

        System.out.println();

        revista2.exibirInformacoes();
    }
}