package Atividade10;

public class Main {
    public static void main(String[] args) {
        Onibus onibus1 = new Onibus("Mercedes-Benz O500", 44, 5.00);
        onibus1.exibirInformacoes();
        onibus1.mover();
        System.out.println();

        Onibus onibus2 = new Onibus("Volvo B270F", 40, 4.50);
        onibus2.exibirInformacoes();
        onibus2.mover();
        System.out.println();

        Bicicleta bicicleta1 = new Bicicleta("Caloi Elite", 1, "Mountain bike");
        bicicleta1.exibirInformacoes();
        bicicleta1.mover();
        System.out.println();

        Bicicleta bicicleta2 = new Bicicleta("Tandem Sport", 2, "Tandem");
        bicicleta2.exibirInformacoes();
        bicicleta2.mover();
    }
}
