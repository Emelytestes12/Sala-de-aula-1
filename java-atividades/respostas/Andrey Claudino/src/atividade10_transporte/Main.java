package atividade10_transporte;

public class Main {
    public static void main(String[] args) {
        Onibus onibus1 = new Onibus("Marcopolo Torino", 40, 4.50);
        Onibus onibus2 = new Onibus("Mercedes-Benz O500", 50, 5.00);
        Bicicleta bicicleta1 = new Bicicleta("Caloi Aro 29", 1, "Mountain bike");
        Bicicleta bicicleta2 = new Bicicleta("Monark Barra Circular", 1, "Urbana");

        onibus1.exibirInformacoes();
        onibus1.mover();
        System.out.println("----------------------------");
        onibus2.exibirInformacoes();
        onibus2.mover();
        System.out.println("----------------------------");
        bicicleta1.exibirInformacoes();
        bicicleta1.mover();
        System.out.println("----------------------------");
        bicicleta2.exibirInformacoes();
        bicicleta2.mover();
    }
}
