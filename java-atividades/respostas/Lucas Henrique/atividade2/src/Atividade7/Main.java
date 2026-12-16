package Atividade7;

public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro("Dom Casmurro", 1899, "Machado de Assis");
        livro1.exibirInformacoes();
        System.out.println();

        Livro livro2 = new Livro("Capitaes da Areia", 1937, "Jorge Amado");
        livro2.exibirInformacoes();
        System.out.println();

        Revista revista1 = new Revista("Superinteressante", 2026, 480);
        revista1.exibirInformacoes();
        System.out.println();

        Revista revista2 = new Revista("Galileu", 2026, 395);
        revista2.exibirInformacoes();
    }
}
