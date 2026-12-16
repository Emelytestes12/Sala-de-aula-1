package Resposta1;

// Main.java
public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Mariana Silva", 6500.00, 1800.00);
        Vendedor vendedor = new Vendedor("Lucas Oliveira", 2500.00, 950.00);

        System.out.println("=== Gerente ===");
        gerente.exibirDados();
        System.out.printf("Salário calculado: R$ %.2f%n%n", gerente.calcularSalario());

        System.out.println("=== Vendedor ===");
        vendedor.exibirDados();
        System.out.printf("Salário calculado: R$ %.2f%n", vendedor.calcularSalario());
    }
}
