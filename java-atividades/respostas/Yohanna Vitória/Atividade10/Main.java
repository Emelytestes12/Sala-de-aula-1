public class Main {
    public static void main(String[] args) {
        Onibus onibus1 = new Onibus("Mercedes-Benz O500", 50, 4.50);
        Onibus onibus2 = new Onibus("Volvo B8R", 45, 5.00);

        Bicicleta bike1 = new Bicicleta("Mountain Bike", 1, "Montanha");
        Bicicleta bike2 = new Bicicleta("Speed 700", 1, "Estrada");

        System.out.println("=== Ônibus ===");
        onibus1.exibirInformacoes();
        onibus2.exibirInformacoes();

        System.out.println("=== Bicicletas ===");
        bike1.exibirInformacoes();
        bike2.exibirInformacoes();
    }
}
