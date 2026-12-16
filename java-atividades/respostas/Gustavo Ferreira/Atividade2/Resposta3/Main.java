package Resposta3;

// Main.java
public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro("Toyota", "Corolla", 2024, 4);
        Moto moto = new Moto("Honda", "CB 500F", 2023, 471);

        System.out.println("=== Carro ===");
        carro.exibirInformacoes();
        carro.ligar();

        System.out.println("\n=== Moto ===");
        moto.exibirInformacoes();
        moto.ligar();
    }
}
