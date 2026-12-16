public class Main {
    public static void main(String[] args) {
        Carro carro1 = new Carro("Onix", "Chevrolet", 2022);
        Carro carro2 = new Carro("Civic", "Honda", 2021);

        carro1.exibirInformacoes();
        carro1.ligar();
        carro1.ligar();
        carro1.desligar();

        carro2.ligar();
        carro2.exibirInformacoes();
    }
}
