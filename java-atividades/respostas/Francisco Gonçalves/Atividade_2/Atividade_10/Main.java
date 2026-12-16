public class Main {
    public static void main(String[] args) {
        Onibus o1 = new Onibus("Mercedes-Benz O500", 45, 4.50);
        Onibus o2 = new Onibus("Volvo B270F", 50, 5.20);

        Bicicleta b1 = new Bicicleta("Caloi Elite", 1, "Mountain Bike");
        Bicicleta b2 = new Bicicleta("Sense Move", 1, "Urbana");

        o1.mover();
        o1.exibirInformacoes();
        o2.mover();
        o2.exibirInformacoes();

        b1.mover();
        b1.exibirInformacoes();
        b2.mover();
        b2.exibirInformacoes();
    }
}