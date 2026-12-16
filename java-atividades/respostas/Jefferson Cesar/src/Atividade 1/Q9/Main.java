public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro("Dom Casmurro", "Machado de Assis", 256);
        Livro livro2 = new Livro("O Hobbit", "J. R. R. Tolkien", 310);
        Livro livro3 = new Livro("A Revolucao dos Bichos", "George Orwell", 152);

        livro1.mostrarDetalhes();
        livro1.abrirLivro();
        livro1.fecharLivro();

        livro2.mostrarDetalhes();
        livro2.abrirLivro();

        livro3.mostrarDetalhes();
        livro3.abrirLivro();
        livro3.mostrarDetalhes();
    }
}
