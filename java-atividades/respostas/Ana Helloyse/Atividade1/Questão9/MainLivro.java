package Atividade1.Questão9;

public class MainLivro {

    public static void main(String[] args) {

        Livro livro1 = new Livro("Harry Potter e a Pedra Filosofal", "J.K. Rowling", 309, false);
        Livro livro2 = new Livro("O Senhor dos Anéis: A Sociedade do Anel", "J.R.R. Tolkien", 423, true);
        Livro livro3 = new Livro("1984", "George Orwell", 328, false);

        System.out.println("--------- LIVRO 1 ---------");

        livro1.mostrarDetalhes();
        livro1.abrirLivro();
        livro1.mostrarDetalhes();
        System.out.println("----------------------------");

        System.out.println("--------- LIVRO 2 ---------");
        livro2.mostrarDetalhes();
        livro2.fecharLivro();
        livro2.mostrarDetalhes();
        System.out.println("----------------------------");

        System.out.println("--------- LIVRO 3 ---------");
        livro3.mostrarDetalhes();
        livro3.abrirLivro();
        livro3.mostrarDetalhes();
        System.out.println("----------------------------");
    }
}
