package atividade05_sistema_bancario;

public class Main {
    public static void main(String[] args) {
        ContaCorrente corrente = new ContaCorrente("Maria Silva", 1000.00, 2.50);
        ContaPoupanca poupanca = new ContaPoupanca("João Pereira", 500.00, 0.005);

        System.out.println("=== Conta Corrente ===");
        corrente.exibirSaldo();
        corrente.depositar(500.00);
        corrente.sacar(200.00);
        corrente.sacar(-10.00);      // valor inválido
        corrente.depositar(0);       // valor inválido
        corrente.sacar(5000.00);     // saldo insuficiente
        corrente.exibirSaldo();

        System.out.println();
        System.out.println("=== Conta Poupança ===");
        poupanca.exibirSaldo();
        poupanca.depositar(250.00);
        poupanca.sacar(300.00);      // sem taxa
        poupanca.sacar(1000.00);     // saldo insuficiente
        poupanca.sacar(0);           // valor inválido
        poupanca.exibirSaldo();
    }
}
