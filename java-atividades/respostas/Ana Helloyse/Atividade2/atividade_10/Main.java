public class Main {
    public static void main(String[] args) {
        Onibus onibus1 = new Onibus("Mercedes-Benz O500", 45, 4.50);
        Onibus onibus2 = new Onibus("Marcopolo Torino", 60, 5.00);
        Bicicleta bicicleta1 = new Bicicleta("Caloi Elite", 1, "Mountain bike");
        Bicicleta bicicleta2 = new Bicicleta("Monark BMX", 1, "BMX");

        System.out.println("===== ÔNIBUS 1 =====");
        onibus1.exibirInformacoes();
        onibus1.mover();

        System.out.println();
        System.out.println("===== ÔNIBUS 2 =====");
        onibus2.exibirInformacoes();
        onibus2.mover();

        System.out.println();
        System.out.println("===== BICICLETA 1 =====");
        bicicleta1.exibirInformacoes();
        bicicleta1.mover();

        System.out.println();
        System.out.println("===== BICICLETA 2 =====");
        bicicleta2.exibirInformacoes();
        bicicleta2.mover();
    }
}
