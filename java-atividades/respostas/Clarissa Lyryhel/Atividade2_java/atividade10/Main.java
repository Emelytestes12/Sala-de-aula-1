package atividade10;

public class Main {
    public static void main(String[] args) {
        Onibus onibus1 = new Onibus("Mercedes", 40, 4.50);
        Onibus onibus2 = new Onibus("Volkswagen", 50, 5.00);

        Bicicleta bicicleta1 = new Bicicleta("Caloi", 1, "Mountain bike");
        Bicicleta bicicleta2 = new Bicicleta("Sense", 1, "Urbana");

        onibus1.exibirInformacoes();
        onibus1.mover();

        System.out.println();

        onibus2.exibirInformacoes();
        onibus2.mover();

        System.out.println();

        bicicleta1.exibirInformacoes();
        bicicleta1.mover();

        System.out.println();

        bicicleta2.exibirInformacoes();
        bicicleta2.mover();
    }
}