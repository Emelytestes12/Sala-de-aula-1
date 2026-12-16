public class Atividade10 {

    public static void main(String[] args) {

        Onibus onibus1 = new Onibus("Mercedes-Benz", 50, 5.50);
        Onibus onibus2 = new Onibus("Volvo", 60, 6.00);

        Bicicleta bicicleta1 = new Bicicleta("Caloi", 1, "Mountain Bike");
        Bicicleta bicicleta2 = new Bicicleta("Sense", 1, "Speed");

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

class Transporte {

    private String modelo;
    private int capacidadePassageiros;

    public Transporte(String modelo, int capacidadePassageiros) {
        this.modelo = modelo;
        this.capacidadePassageiros = capacidadePassageiros;
    }

    public void mover() {
        System.out.println("Transporte em movimento.");
    }

    public void exibirInformacoes() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Capacidade de passageiros: " + capacidadePassageiros);
    }

    public String getModelo() {
        return modelo;
    }

    public int getCapacidadePassageiros() {
        return capacidadePassageiros;
    }
}

class Onibus extends Transporte {

    private double tarifa;

    public Onibus(String modelo, int capacidadePassageiros, double tarifa) {
        super(modelo, capacidadePassageiros);
        this.tarifa = tarifa;
    }

    @Override
    public void mover() {
        System.out.println("Ônibus transportando passageiros");
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("=== ONIBUS ===");
        super.exibirInformacoes();
        System.out.println("Tarifa: R$ " + tarifa);
    }
}

class Bicicleta extends Transporte {

    private String tipo;

    public Bicicleta(String modelo, int capacidadePassageiros, String tipo) {
        super(modelo, capacidadePassageiros);
        this.tipo = tipo;
    }

    @Override
    public void mover() {
        System.out.println("Bicicleta em movimento");
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("=== BICICLETA ===");
        super.exibirInformacoes();
        System.out.println("Tipo: " + tipo);
    }
}