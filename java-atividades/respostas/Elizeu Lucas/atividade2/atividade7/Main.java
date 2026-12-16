public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro("Dom Casmurro", 1899, "Machado de Assis");
        Livro livro2 = new Livro("O Cortiço", 1890, "Aluísio Azevedo");
        Revista revista1 = new Revista("Ciência Hoje", 2025, 100);
        Revista revista2 = new Revista("Tecnologia", 2026, 20);

        livro1.exibirInformacoes();
        System.out.println();
        livro2.exibirInformacoes();
        System.out.println();
        revista1.exibirInformacoes();
        System.out.println();
        revista2.exibirInformacoes();
    }
}
