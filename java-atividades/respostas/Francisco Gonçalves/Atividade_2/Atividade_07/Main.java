public class Main {
    public static void main(String[] args) {
        Livro l1 = new Livro("Clean Code", 2008, "Robert C. Martin");
        Livro l2 = new Livro("Java: Como Programar", 2016, "Paul Deitel");

        Revista r1 = new Revista("National Geographic", 2025, 310);
        Revista r2 = new Revista("Superinteressante", 2026, 452);

        l1.exibirInformacoes();
        l2.exibirInformacoes();
        r1.exibirInformacoes();
        r2.exibirInformacoes();
    }
}