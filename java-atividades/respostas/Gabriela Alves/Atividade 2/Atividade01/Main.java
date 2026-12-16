public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Ana", 5000.00, 1200.00);
        Vendedor vendedor = new Vendedor("Carlos", 2500.00, 650.00);

        System.out.println("=== GERENTE ===");
        gerente.exibirDados();

        System.out.println("\n=== VENDEDOR ===");
        vendedor.exibirDados();
    }
}
