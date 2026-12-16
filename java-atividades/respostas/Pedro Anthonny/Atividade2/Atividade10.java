//Atividade 10 — Sistema de Transporte

class Transporte {
    private String modelo;
    private int capacidadePassageiros;

    public Transporte(String modelo, int capacidadePassageiros) {
        this.modelo = modelo;
        this.capacidadePassageiros = capacidadePassageiros;
    }

    public void mover() {
        System.out.println("Transporte em movimento");
    }

    public void exibirInformacoes() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Capacidade: " + capacidadePassageiros + " passageiros");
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
        System.out.println("Tipo: Ônibus");
        super.exibirInformacoes();
        System.out.printf("Tarifa: R$ %.2f%n", tarifa);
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
        System.out.println("Tipo: Bicicleta");
        super.exibirInformacoes();
        System.out.println("Categoria: " + tipo);
    }
}

public class Atividade10 {
    public static void main(String[] args) {
        Onibus onibus1 = new Onibus("Marcopolo Torino", 40, 4.50);
        Onibus onibus2 = new Onibus("Mercedes O500", 50, 5.00);
        Bicicleta bicicleta1 = new Bicicleta("Caloi Explorer", 1, "Mountain bike");
        Bicicleta bicicleta2 = new Bicicleta("Sense Move", 1, "Urbana");

        onibus1.exibirInformacoes();
        onibus1.mover();
        System.out.println("-----------------------");
        onibus2.exibirInformacoes();
        onibus2.mover();
        System.out.println("-----------------------");
        bicicleta1.exibirInformacoes();
        bicicleta1.mover();
        System.out.println("-----------------------");
        bicicleta2.exibirInformacoes();
        bicicleta2.mover();
    }
}