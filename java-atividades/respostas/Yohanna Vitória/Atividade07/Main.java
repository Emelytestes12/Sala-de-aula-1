public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro("O Senhor dos Anéis", 1954, "J.R.R. Tolkien");
        Livro livro2 = new Livro("Dom Casmurro", 1899, "Machado de Assis");

        Revista revista1 = new Revista("Veja", 2024, 2890);
        Revista revista2 = new Revista("National Geographic", 2024, 156);

        System.out.println("=== Livros ===");
        livro1.exibirInformacoes();
        livro2.exibirInformacoes();

        System.out.println("=== Revistas ===");
        revista1.exibirInformacoes();
        revista2.exibirInformacoes();
    }
}
