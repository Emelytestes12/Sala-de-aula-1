public class Main {
    public static void main(String[] args) {
        Onibus onibus1 = new Onibus("Urbano", 40, 4.5);
        onibus1.exibirInformacoes();
        onibus1.mover();
        System.out.println();

        Onibus onibus2 = new Onibus("Rodoviário", 50, 25);
        onibus2.exibirInformacoes();
        onibus2.mover();
        System.out.println();

        Bicicleta bike1 = new Bicicleta("Caloi", 1, "Mountain bike");
        bike1.exibirInformacoes();
        bike1.mover();
        System.out.println();

        Bicicleta bike2 = new Bicicleta("Oggi", 1, "Speed");
        bike2.exibirInformacoes();
        bike2.mover();
        System.out.println();

    }
}
