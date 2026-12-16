public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Ana Souza", 8000.00, 2500.00);
        Vendedor vendedor = new Vendedor("Carlos Lima", 3000.00, 1200.00);

        gerente.exibirDados();
        System.out.println();
        vendedor.exibirDados();
    }
}
