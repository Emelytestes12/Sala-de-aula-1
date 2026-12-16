package CadastroLivros;

public class Main {
    public static void main(String[] args) {

        Livro livro1 = new Livro();
        livro1.titulo = "Dom Casmurro";
        livro1.autor = "Machado de Assis";
        livro1.numeroPaginas = 256;
        livro1.mostrarDetalhes();
        livro1.abrirLivro();
        livro1.fecharLivro();

        Livro livro2 = new Livro();
        livro2.titulo = "O Pequeno Principe";
        livro2.autor = "Antoine de Saint-Exupery";
        livro2.numeroPaginas = 96;
        livro2.mostrarDetalhes();
        livro2.abrirLivro();
        livro2.fecharLivro();

        Livro livro3 = new Livro();
        livro3.titulo = "Harry Potter";
        livro3.autor = "J.K. Rowling";
        livro3.numeroPaginas = 300;
        livro3.mostrarDetalhes();
        livro3.abrirLivro();
        livro3.fecharLivro();
    }
}

