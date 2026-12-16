public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Ana", 5000, 1000);
        gerente.exibirDados();
        System.out.println();

        Vendedor vendedor = new Vendedor("Pedro", 2500, 500);
        vendedor.exibirDados();
        System.out.println();

    }
}
