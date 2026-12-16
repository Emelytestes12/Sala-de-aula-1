public class Main {
    public static void main(String[] args) {
        Onibus onibus1 = new Onibus("Mercedes OF-1721", 46, 4.50);
        Onibus onibus2 = new Onibus("Volvo B270F", 42, 5.00);
        Bicicleta bicicleta1 = new Bicicleta("Caloi Explorer", 1, "Mountain bike");
        Bicicleta bicicleta2 = new Bicicleta("Oggi Hacker", 1, "Urbana");

        System.out.println("=== ÔNIBUS ===");
        onibus1.exibirInformacoes();
        onibus1.mover();
        System.out.println();
        onibus2.exibirInformacoes();
        onibus2.mover();

        System.out.println("\n=== BICICLETAS ===");
        bicicleta1.exibirInformacoes();
        bicicleta1.mover();
        System.out.println();
        bicicleta2.exibirInformacoes();
        bicicleta2.mover();
    }
}
