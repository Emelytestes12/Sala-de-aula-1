public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Mariana Silva", 5000.00, 1500.00);
        Vendedor vendedor = new Vendedor("Carlos Souza", 2500.00, 850.00);

        gerente.exibirDados();
        vendedor.exibirDados();
    }
}
