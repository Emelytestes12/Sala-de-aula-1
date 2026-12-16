package Atividade1.Questão9;

public class Livro {
    
    String titulo;
    String autor;
    int numeroPaginas;
    boolean aberto;

public Livro(String titulo, String autor, int numeroPaginas, boolean aberto) {
    this.titulo = titulo;
    this.autor = autor;
    this.numeroPaginas = numeroPaginas;
    this.aberto = aberto;
}

public void abrirLivro() {
    aberto = true;
    System.out.println("O livro '" + titulo + "' foi aberto.");
}

public void fecharLivro() {
    aberto = false;
    System.out.println("O livro '" + titulo + "' foi fechado.");

}

 public void mostrarDetalhes() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Número de páginas: " + numeroPaginas);

        if (aberto) {
            System.out.println("Estado: Aberto");
        } else {
            System.out.println("Estado: Fechado");
        }

    }
}
