public class Main {
    public static void main(String[] args) {
        Onibus o1 = new Onibus("Marcopolo Torino", 40, 4.5);
        Onibus o2 = new Onibus("Mercedes O500", 50, 5.0);
        Bicicleta b1 = new Bicicleta("Caloi 10", 1, "Urbana");
        Bicicleta b2 = new Bicicleta("Oggi 7.0", 1, "Mountain bike");

        o1.exibirInformacoes();
        o1.mover();
        System.out.println();

        o2.exibirInformacoes();
        o2.mover();
        System.out.println();

        b1.exibirInformacoes();
        b1.mover();
        System.out.println();

        b2.exibirInformacoes();
        b2.mover();
    }
}
