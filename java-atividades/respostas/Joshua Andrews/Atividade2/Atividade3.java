public class Atividade3 {

    public static void main(String[] args) {

        Carro carro1 = new Carro("Toyota", "Corolla", 2022, 4);

        Moto moto1 = new Moto("Honda", "CB 500", 2023, 500);

        carro1.exibirInformacoes();
        carro1.ligar();

        System.out.println();

        moto1.exibirInformacoes();
        moto1.ligar();

    }
}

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
        System.out.println("Veiculo ligado!");
    }

    public void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAno() {
        return ano;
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
        System.out.println("=== CARRO ===");
        super.exibirInformacoes();
        System.out.println("Numero de portas: " + numeroPortas);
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
        System.out.println("=== MOTO ===");
        super.exibirInformacoes();
        System.out.println("Cilindradas: " + cilindradas);
    }
}