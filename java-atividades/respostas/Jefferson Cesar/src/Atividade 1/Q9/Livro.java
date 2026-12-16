public class Livro {
    private String titulo;
    private String autor;
    private int numeroPaginas;
    private boolean aberto;

    public Livro(String titulo, String autor, int numeroPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
        this.aberto = false;
    }

    public void abrirLivro() {
        if (!aberto) {
            aberto = true;
            System.out.println(titulo + " foi aberto.");
        } else {
            System.out.println(titulo + " ja esta aberto.");
        }
    }

    public void fecharLivro() {
        if (aberto) {
            aberto = false;
            System.out.println(titulo + " foi fechado.");
        } else {
            System.out.println(titulo + " ja esta fechado.");
        }
    }

    public void mostrarDetalhes() {
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Numero de paginas: " + numeroPaginas);
        System.out.println("Estado: " + (aberto ? "Aberto" : "Fechado"));
        System.out.println();
    }
}
