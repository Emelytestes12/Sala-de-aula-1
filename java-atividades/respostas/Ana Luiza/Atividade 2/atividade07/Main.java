package atividade07;

public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro("Quarto de despejo", 1960, "Carolina Maria de Jesus");
        Livro livro2 = new Livro("Cabeça do santo", 2015, "Socorro Acioli");
        Revista revista1 = new Revista("Hora da estrela", 2024, 23);
        Revista revista2 = new Revista("Veja", 2023, 2870);

        livro1.exibirInformacoes();
        System.out.println();
        livro2.exibirInformacoes();
        System.out.println();
        revista1.exibirInformacoes();
        System.out.println();
        revista2.exibirInformacoes();
    }
}
