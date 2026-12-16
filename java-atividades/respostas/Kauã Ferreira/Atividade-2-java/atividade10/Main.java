public class Main {
    public static void main(String[] args) {
        Onibus o1 = new Onibus("Mercedes O500", 40, 4.50);
        Onibus o2 = new Onibus("Volvo B270F", 50, 5.00);
        Bicicleta b1 = new Bicicleta("Caloi 10", 1, "Urbana");
        Bicicleta b2 = new Bicicleta("Trek X", 1, "Mountain bike");
        o1.exibirInformacoes(); o1.mover();
        o2.exibirInformacoes(); o2.mover();
        b1.exibirInformacoes(); b1.mover();
        b2.exibirInformacoes(); b2.mover();
    }
}
