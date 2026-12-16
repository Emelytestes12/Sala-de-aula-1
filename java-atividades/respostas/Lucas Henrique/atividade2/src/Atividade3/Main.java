package Atividade3;

public class Main {
    public static void main(String[] args) {
        Carro carro1 = new Carro("Toyota", "Corolla", 2023, 4);
        carro1.exibirInformacoes();
        carro1.ligar();

        System.out.println();

        Moto moto1 = new Moto("Honda", "CB 500", 2022, 500);
        moto1.exibirInformacoes();
        moto1.ligar();
    }
}
