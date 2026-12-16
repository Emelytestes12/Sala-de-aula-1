package Resposta10;

// Main.java
public class Main {
    public static void main(String[] args) {
        Onibus onibus1 = new Onibus("Mercedes-Benz OF-1721", 44, 4.80);
        Onibus onibus2 = new Onibus("Volvo B270F", 48, 5.20);

        Bicicleta bike1 = new Bicicleta("Caloi Explorer", 1, "Mountain Bike");
        Bicicleta bike2 = new Bicicleta("Sense Move", 1, "Urbana");

        System.out.println("=== Ônibus 1 ===");
        onibus1.exibirInformacoes();
        onibus1.mover();

        System.out.println("\n=== Ônibus 2 ===");
        onibus2.exibirInformacoes();
        onibus2.mover();

        System.out.println("\n=== Bicicleta 1 ===");
        bike1.exibirInformacoes();
        bike1.mover();

        System.out.println("\n=== Bicicleta 2 ===");
        bike2.exibirInformacoes();
        bike2.mover();
    }
}
