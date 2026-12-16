package Atividade2.Funcionarios;

public class Main {

    public static void main(String[] args) {

        Gerente gerente = new Gerente("Carlos", 4500, 1000);

        Vendedor vendedor = new Vendedor("João", 1800, 500);

        System.out.println("=== DADOS DO GERENTE ===");
        gerente.exibirDados();

        System.out.println("\n=== DADOS DO VENDEDOR ===");
        vendedor.exibirDados();
    }
}
