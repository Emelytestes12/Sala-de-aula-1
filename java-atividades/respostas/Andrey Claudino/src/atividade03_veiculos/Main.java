package atividade03_veiculos;

public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro("Toyota", "Corolla", 2023, 4);
        Moto moto = new Moto("Honda", "CB 500", 2022, 500);

        System.out.println("=== Carro ===");
        carro.exibirInformacoes();
        carro.ligar();

        System.out.println();
        System.out.println("=== Moto ===");
        moto.exibirInformacoes();
        moto.ligar();
    }
}
