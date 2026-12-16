public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro("Dom Casmurro", 1899, "Machado de Assis");
        livro1.exibirInformacoes();
        System.out.println("Prazo: " + livro1.calcularPrazoEmprestimo() + " dias");
        System.out.println();

        Livro livro2 = new Livro("O Cortiço", 1890, "Aluísio Azevedo");
        livro2.exibirInformacoes();
        System.out.println("Prazo: " + livro2.calcularPrazoEmprestimo() + " dias");
        System.out.println();

        Revista revista1 = new Revista("Ciência Hoje", 2026, 1);
        revista1.exibirInformacoes();
        System.out.println("Prazo: " + revista1.calcularPrazoEmprestimo() + " dias");
        System.out.println();

        Revista revista2 = new Revista("Tecnologia", 2026, 2);
        revista2.exibirInformacoes();
        System.out.println("Prazo: " + revista2.calcularPrazoEmprestimo() + " dias");
        System.out.println();

    }
}
