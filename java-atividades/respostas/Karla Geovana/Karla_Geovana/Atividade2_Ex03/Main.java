public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro("Fiat", "Uno", 2015, 4);
        Moto moto = new Moto("Honda", "CG 160", 2020, 160);

        carro.ligar();
        carro.exibirInformacoes();
        moto.ligar();
        moto.exibirInformacoes();
    }
}
