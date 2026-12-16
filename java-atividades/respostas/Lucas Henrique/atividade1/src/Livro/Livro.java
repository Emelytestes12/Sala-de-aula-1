package Livro;

class Livro {
    String titulo;
    String autor;
    int numeroPaginas;
    boolean aberto;

    void abrirLivro() {
        if (this.aberto) {
            System.out.println("O livro " + this.titulo + " ja esta aberto.");
        } else {
            this.aberto = true;
            System.out.println("O livro " + this.titulo + " foi aberto.");
        }
    }

    void fecharLivro() {
        if (!this.aberto) {
            System.out.println("O livro " + this.titulo + " ja esta fechado.");
        } else {
            this.aberto = false;
            System.out.println("O livro " + this.titulo + " foi fechado.");
        }
    }

    void mostrarDetalhes() {
        System.out.println("Titulo: " + this.titulo);
        System.out.println("Autor: " + this.autor);
        System.out.println("Numero de paginas: " + this.numeroPaginas);
    }
}
