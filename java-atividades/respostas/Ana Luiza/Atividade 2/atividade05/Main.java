package atividade05;

public class Main {
    public static void main(String[] args) {
        ContaCorrente corrente = new ContaCorrente("Andresa Vitoria", 1000.00, 5.00);
        ContaPoupanca poupanca = new ContaPoupanca("José Luann", 500.00, 0.5);

        System.out.println("=== Conta Corrente ===");
        corrente.depositar(500.00);
        corrente.sacar(300.00);
        corrente.sacar(5000.00);
        corrente.depositar(-50.00);
        corrente.exibirSaldo();

        System.out.println();
        System.out.println("=== Conta Poupança ===");
        poupanca.depositar(1000.00);
        poupanca.sacar(800.00);
        poupanca.sacar(-10.00);
        poupanca.sacar(9999.00);
        poupanca.exibirSaldo();
    }
}
