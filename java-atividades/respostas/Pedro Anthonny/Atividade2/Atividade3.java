//Atividade 3 — Sistema de Veículos

class Veiculo {
    private String marca;
    private String modelo;
    private int ano;

    public Veiculo(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }

    public void ligar() {
        System.out.println("Veículo ligado!");
    }

    public void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
    }
}

class Carro extends Veiculo {
    private int numeroPortas;

    public Carro(String marca, String modelo, int ano, int numeroPortas) {
        super(marca, modelo, ano);
        this.numeroPortas = numeroPortas;
    }

    @Override
    public void ligar() {
        System.out.println("Carro ligado!");
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("Tipo: Carro");
        super.exibirInformacoes();
        System.out.println("Número de portas: " + numeroPortas);
    }
}

class Moto extends Veiculo {
    private int cilindradas;

    public Moto(String marca, String modelo, int ano, int cilindradas) {
        super(marca, modelo, ano);
        this.cilindradas = cilindradas;
    }

    @Override
    public void ligar() {
        System.out.println("Moto ligada!");
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("Tipo: Moto");
        super.exibirInformacoes();
        System.out.println("Cilindradas: " + cilindradas);
    }
}

public class Atividade3 {
    public static void main(String[] args) {
        Carro carro = new Carro("Honda", "Civic", 2020, 4);
        Moto moto = new Moto("Yamaha", "MT-03", 2022, 321);

        carro.exibirInformacoes();
        carro.ligar();
        System.out.println("-----------------------");

        moto.exibirInformacoes();
        moto.ligar();
        System.out.println("-----------------------");
    }
}