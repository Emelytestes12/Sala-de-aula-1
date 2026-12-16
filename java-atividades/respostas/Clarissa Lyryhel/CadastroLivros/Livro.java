package CadastroLivros;

public class Livro {
    String titulo;
    String autor;
    int numeroPaginas;

     void abrirLivro() {
        System.out.println("Livro aberto!");
    }

    void fecharLivro() {
        System.out.println("Livro fechado!");
    }

    void mostrarDetalhes() {
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Numero de paginas: " + numeroPaginas);
    }

}
