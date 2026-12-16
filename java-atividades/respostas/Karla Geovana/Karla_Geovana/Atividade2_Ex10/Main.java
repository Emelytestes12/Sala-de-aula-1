public class Main {
    public static void main(String[] args) {
        Onibus onibus1 = new Onibus("Mercedes", 40, 4.5);
        Onibus onibus2 = new Onibus("Volvo", 50, 5.0);
        Bicicleta bike1 = new Bicicleta("Caloi", 1, "Urbana");
        Bicicleta bike2 = new Bicicleta("Monark", 1, "Mountain bike");

        onibus1.exibirInformacoes();
        onibus2.exibirInformacoes();
        bike1.exibirInformacoes();
        bike2.exibirInformacoes();
    }
}
