package Atividade01;
public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Carlos Silva", 5000.0, 1500.0);
        Vendedor vendedor = new Vendedor("Ana Souza", 2500.0, 800.0);

        gerente.exibirDados();
        vendedor.exibirDados();
    }
}
