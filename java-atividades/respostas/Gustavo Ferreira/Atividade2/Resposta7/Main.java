package Resposta7;

// Main.java
public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro("Clean Code", 2008, "Robert C. Martin");
        Livro livro2 = new Livro("Dom Casmurro", 1899, "Machado de Assis");

        Revista revista1 = new Revista("Ciência Hoje", 2025, 412);
        Revista revista2 = new Revista("Superinteressante", 2026, 480);

        System.out.println("=== Livro 1 ===");
        livro1.exibirInformacoes();

        System.out.println("\n=== Livro 2 ===");
        livro2.exibirInformacoes();

        System.out.println("\n=== Revista 1 ===");
        revista1.exibirInformacoes();

        System.out.println("\n=== Revista 2 ===");
        revista2.exibirInformacoes();
    }
}