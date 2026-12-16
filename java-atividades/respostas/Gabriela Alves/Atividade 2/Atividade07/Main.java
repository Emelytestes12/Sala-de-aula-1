public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro("Dom Casmurro", 1899, "Machado de Assis");
        Livro livro2 = new Livro("A Hora da Estrela", 1977, "Clarice Lispector");
        Revista revista1 = new Revista("Ciência Hoje", 2025, 410);
        Revista revista2 = new Revista("National Geographic", 2024, 8);

        System.out.println("=== LIVROS ===");
        livro1.exibirInformacoes();
        System.out.println();
        livro2.exibirInformacoes();

        System.out.println("\n=== REVISTAS ===");
        revista1.exibirInformacoes();
        System.out.println();
        revista2.exibirInformacoes();
    }
}
