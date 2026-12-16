public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Carlos", 5000.0, 1500.0);
        Vendedor vendedor = new Vendedor("Mariana", 2500.0, 800.0);

        System.out.println("=== Dados do Gerente ===");
        gerente.exibirDados();

        System.out.println("=== Dados do Vendedor ===");
        vendedor.exibirDados();
    }
}
