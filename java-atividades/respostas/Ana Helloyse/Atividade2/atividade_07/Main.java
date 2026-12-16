public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro("Dom Casmurro", 1899, "Machado de Assis");
        Livro livro2 = new Livro("Capitães da Areia", 1937, "Jorge Amado");
        Revista revista1 = new Revista("Superinteressante", 2024, 450);
        Revista revista2 = new Revista("Veja", 2025, 2920);

        System.out.println("===== LIVROS =====");
        livro1.exibirInformacoes();
        System.out.println("Prazo de empréstimo: " + livro1.calcularPrazoEmprestimo() + " dias");
        System.out.println();
        livro2.exibirInformacoes();
        System.out.println("Prazo de empréstimo: " + livro2.calcularPrazoEmprestimo() + " dias");

        System.out.println();
        System.out.println("===== REVISTAS =====");
        revista1.exibirInformacoes();
        System.out.println("Prazo de empréstimo: " + revista1.calcularPrazoEmprestimo() + " dias");
        System.out.println();
        revista2.exibirInformacoes();
        System.out.println("Prazo de empréstimo: " + revista2.calcularPrazoEmprestimo() + " dias");
    }
}
