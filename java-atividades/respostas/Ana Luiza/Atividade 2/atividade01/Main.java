package atividade01;

public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Reuel Rodrigues", 2500.00, 1200.00);
        Vendedor vendedor = new Vendedor("Ana luiza", 5000.00, 900.00);

        gerente.exibirDados();
        System.out.println("Salário do gerente: R$ " + String.format("%.2f", gerente.calcularSalario()));
        System.out.println();
        vendedor.exibirDados();
        System.out.println("Salário do vendedor: R$ " + String.format("%.2f", vendedor.calcularSalario()));
    }
}
