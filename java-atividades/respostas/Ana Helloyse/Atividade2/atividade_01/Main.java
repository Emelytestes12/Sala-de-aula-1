public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Carlos Silva", 8000.00, 2500.00);
        Vendedor vendedor = new Vendedor("Ana Souza", 3000.00, 1200.00);

        System.out.println("===== GERENTE =====");
        gerente.exibirDados();
        System.out.println("Salário calculado: R$ " + String.format("%.2f", gerente.calcularSalario()));

        System.out.println();
        System.out.println("===== VENDEDOR =====");
        vendedor.exibirDados();
        System.out.println("Salário calculado: R$ " + String.format("%.2f", vendedor.calcularSalario()));
    }
}
