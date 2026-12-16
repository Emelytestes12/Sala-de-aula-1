public class Main {
    public static void main(String[] args) {
        Livro l1 = new Livro("Dom Casmurro", 1899, "Machado de Assis");
        Livro l2 = new Livro("Vidas Secas", 1938, "Graciliano Ramos");
        Revista r1 = new Revista("Superinteressante", 2024, 450);
        Revista r2 = new Revista("Veja", 2025, 2900);

        l1.exibirInformacoes();
        System.out.println("Prazo: " + l1.calcularPrazoEmprestimo() + " dias");
        System.out.println();

        l2.exibirInformacoes();
        System.out.println("Prazo: " + l2.calcularPrazoEmprestimo() + " dias");
        System.out.println();

        r1.exibirInformacoes();
        System.out.println("Prazo: " + r1.calcularPrazoEmprestimo() + " dias");
        System.out.println();

        r2.exibirInformacoes();
        System.out.println("Prazo: " + r2.calcularPrazoEmprestimo() + " dias");
    }
}
