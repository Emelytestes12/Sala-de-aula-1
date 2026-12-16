package Atividade07;
public class Main {
    public static void main(String[] args) {
        Livro l1 = new Livro("Clean Code", 2008, "Robert C. Martin");
        Livro l2 = new Livro("Dom Casmurro", 1899, "Machado de Assis");

        Revista r1 = new Revista("Superinteressante", 2025, 450);
        Revista r2 = new Revista("National Geographic", 2026, 312);

        l1.exibirInformacoes();
        l2.exibirInformacoes();
        r1.exibirInformacoes();
        r2.exibirInformacoes();
    }
}
