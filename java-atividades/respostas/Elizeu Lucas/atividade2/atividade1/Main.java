public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Ana", 5000, 1000);
        Vendedor vendedor = new Vendedor("Lucas", 2000, 500);

        gerente.exibirDados();
        System.out.println();
        vendedor.exibirDados();
    }
}
