public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro();
        livro1.titulo = "O Pequeno Príncipe";
        livro1.autor = "Antoine de Saint-Exupéry";
        livro1.numeroPaginas = 96;

        Livro livro2 = new Livro();
        livro2.titulo = "1984";
        livro2.autor = "George Orwell";
        livro2.numeroPaginas = 328;

        Livro livro3 = new Livro();
        livro3.titulo = "O Hobbit";
        livro3.autor = "J. R. R. Tolkien";
        livro3.numeroPaginas = 336;

        livro1.mostrarDetalhes();
        livro1.abrirLivro();
        livro1.fecharLivro();

        livro2.mostrarDetalhes();
        livro2.abrirLivro();
        livro2.fecharLivro();

        livro3.mostrarDetalhes();
        livro3.abrirLivro();
        livro3.fecharLivro();
    }
}