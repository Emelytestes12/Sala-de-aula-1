package atividade07_biblioteca;

public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro("Dom Casmurro", 1899, "Machado de Assis");
        Livro livro2 = new Livro("Clean Code", 2008, "Robert C. Martin");
        Revista revista1 = new Revista("Superinteressante", 2026, 456);
        Revista revista2 = new Revista("Piauí", 2025, 210);

        livro1.exibirInformacoes();
        System.out.println("Prazo de empréstimo: " + livro1.calcularPrazoEmprestimo() + " dias");
        System.out.println("----------------------------");
        livro2.exibirInformacoes();
        System.out.println("Prazo de empréstimo: " + livro2.calcularPrazoEmprestimo() + " dias");
        System.out.println("----------------------------");
        revista1.exibirInformacoes();
        System.out.println("Prazo de empréstimo: " + revista1.calcularPrazoEmprestimo() + " dias");
        System.out.println("----------------------------");
        revista2.exibirInformacoes();
        System.out.println("Prazo de empréstimo: " + revista2.calcularPrazoEmprestimo() + " dias");
    }
}
