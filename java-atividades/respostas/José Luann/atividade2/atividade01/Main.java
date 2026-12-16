public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Carlos Silva", 5000.00, 1500.00);
        Vendedor vendedor = new Vendedor("Ana Souza", 2500.00, 800.00);

        gerente.exibirDados();
        System.out.println("Salário do gerente: R$ " + String.format("%.2f", gerente.calcularSalario()));
        System.out.println();
        vendedor.exibirDados();
        System.out.println("Salário do vendedor: R$ " + String.format("%.2f", vendedor.calcularSalario()));
    }
}
