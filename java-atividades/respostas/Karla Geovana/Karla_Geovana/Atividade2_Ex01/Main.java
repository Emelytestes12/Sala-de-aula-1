public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Carlos", 5000, 1500);
        Vendedor vendedor = new Vendedor("Marina", 2500, 800);

        gerente.exibirDados();
        vendedor.exibirDados();
    }
}