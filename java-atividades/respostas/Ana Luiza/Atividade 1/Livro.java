public class Livro {
    String titulo;
    String autor;
    int numeroPaginas;

    void abrirLivro() {
        System.out.println("O livro " + titulo + " foi aberto.");
    }

    void fecharLivro() {
        System.out.println("O livro " + titulo + " foi fechado.");
    }

    void mostrarDetalhes() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Páginas: " + numeroPaginas);
    }

    public static void main(String[] args) {
        Livro livro1 = new Livro();
        livro1.titulo = "A cabeça do santo";
        livro1.autor = "Socorro Acioli";
        livro1.numeroPaginas = 176;

        Livro livro2 = new Livro();
        livro2.titulo = "Entendendo Algoritmos";
        livro2.autor = " Aditya Y.Bhargava";
        livro2.numeroPaginas = 264 ;

        Livro livro3 = new Livro();
        livro3.titulo = "Quarto de despejo";
        livro3.autor = "Carolina Maria de Jesus";
        livro3.numeroPaginas = 200;

        livro1.mostrarDetalhes();
        livro2.mostrarDetalhes();
        livro3.mostrarDetalhes();

        livro1.abrirLivro();
        livro1.fecharLivro();
        livro2.abrirLivro();
        livro3.abrirLivro();
        livro3.fecharLivro();
    }
}