package Atividade2.Transposte;


public class Main {

    public static void main(String[] args) {

        //  ônibus
        Onibus onibus1 = new Onibus("Mercedes-Benz OF 1721", 45, 5.50);
        Onibus onibus2 = new Onibus("Volkswagen 17.230", 50, 6.00);

        // bicicletas
        Bicicleta bicicleta1 = new Bicicleta("Caloi Explorer", 1, "Mountain Bike");
        Bicicleta bicicleta2 = new Bicicleta("Sense Move", 1, "Urbana");

        // primeiro ônibus
        System.out.println("=== ÔNIBUS 1 ===");
        onibus1.mover();
        onibus1.exibirInformacoes();

        System.out.println();

        // segundo ônibus
        System.out.println("=== ÔNIBUS 2 ===");
        onibus2.mover();
        onibus2.exibirInformacoes();

        System.out.println();

        // primeira bicicleta
        System.out.println("=== BICICLETA 1 ===");
        bicicleta1.mover();
        bicicleta1.exibirInformacoes();

        System.out.println();

        //segunda bicicleta
        System.out.println("=== BICICLETA 2 ===");
        bicicleta2.mover();
        bicicleta2.exibirInformacoes();
    }
}

