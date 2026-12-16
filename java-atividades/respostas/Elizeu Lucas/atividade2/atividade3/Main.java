public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro("Honda", "Civic", 2022, 4);
        Moto moto = new Moto("Honda", "CG 160", 2024, 1);

        carro.exibirInformacoes();
        carro.ligar();
        System.out.println();
        moto.exibirInformacoes();
        moto.ligar();
    }
}
