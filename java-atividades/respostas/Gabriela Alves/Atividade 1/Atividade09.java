public class Atividade09 {

    static class Livro {
        String titulo;
        String autor;
        int numeroPaginas;
        boolean aberto;

        void abrirLivro() {
            aberto = true;
            System.out.println("O livro " + titulo + " foi aberto!");
        }

        void fecharLivro() {
            aberto = false;
            System.out.println("O livro " + titulo + " foi fechado!");
        }

        void mostrarDetalhes() {
            System.out.println("Título: " + titulo);
            System.out.println("Autor: " + autor);
            System.out.println("Número de páginas: " + numeroPaginas);

            if (aberto == true) {
                System.out.println("Estado: Aberto");
            } else {
                System.out.println("Estado: Fechado");
            }

            System.out.println("----------------------");
        }
    }

    public static void main(String[] args) {

        Livro livro1 = new Livro();
        Livro livro2 = new Livro();
        Livro livro3 = new Livro();

        livro1.titulo = "Dom Casmurro";
        livro1.autor = "Machado de Assis";
        livro1.numeroPaginas = 256;
        livro1.aberto = false;

        livro2.titulo = "O Pequeno Príncipe";
        livro2.autor = "Antoine de Saint-Exupéry";
        livro2.numeroPaginas = 96;
        livro2.aberto = false;

        livro3.titulo = "Harry Potter";
        livro3.autor = "J. K. Rowling";
        livro3.numeroPaginas = 300;
        livro3.aberto = false;

        livro1.mostrarDetalhes();
        livro2.mostrarDetalhes();
        livro3.mostrarDetalhes();

        livro1.abrirLivro();
        livro2.abrirLivro();
        livro3.abrirLivro();

        System.out.println("\nFechando os livros:");

        livro1.fecharLivro();
        livro2.fecharLivro();
        livro3.fecharLivro();

        System.out.println("\nEstados finais:");

        livro1.mostrarDetalhes();
        livro2.mostrarDetalhes();
        livro3.mostrarDetalhes();
    }
}