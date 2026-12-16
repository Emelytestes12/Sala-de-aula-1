package Atividade1;

public class Main {
    public static void main(String[] args) {
        Gerente gerente1 = new Gerente("Carlos", 5000.00, 1500.00);
        gerente1.exibirDados();

        System.out.println();

        Vendedor vendedor1 = new Vendedor("Juliana", 2500.00, 800.00);
        vendedor1.exibirDados();
    }
}
