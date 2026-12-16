public class Main {
    public static void main(String[] args) {
        Onibus onibus1 = new Onibus("Urbano", 40, 4.50);
        Onibus onibus2 = new Onibus("Rodoviário", 46, 30);
        Bicicleta bicicleta1 = new Bicicleta("Mountain Bike", 1, "Trilha");
        Bicicleta bicicleta2 = new Bicicleta("City", 1, "Urbana");

        onibus1.exibirInformacoes();
        onibus1.mover();
        System.out.println();
        onibus2.exibirInformacoes();
        onibus2.mover();
        System.out.println();
        bicicleta1.exibirInformacoes();
        bicicleta1.mover();
        System.out.println();
        bicicleta2.exibirInformacoes();
        bicicleta2.mover();
    }
}
