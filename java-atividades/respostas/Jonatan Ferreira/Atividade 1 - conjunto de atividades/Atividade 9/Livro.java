public class Livro {
    String titulo;
    String autor;
    int numeroPaginas;

    void abrirLivro() {
        System.out.println("O livro " + titulo + " foi aberto!");
    }

    void fecharLivro() {
        System.out.println("O livro " + titulo + " foi fechado!");
    }

    void mostrarDetalhes() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Número de páginas: " + numeroPaginas);
        System.out.println("--------------------");
    }
}