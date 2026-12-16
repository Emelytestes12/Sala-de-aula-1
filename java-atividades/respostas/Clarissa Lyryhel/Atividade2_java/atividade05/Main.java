package atividade05;

public class Main {
    public static void main(String[] args) {
        ContaCorrente corrente = new ContaCorrente("Marcos", 1000.00, 5.00);
        ContaPoupanca poupanca = new ContaPoupanca("Julia", 1500.00, 0.02);

        corrente.depositar(200.00);
        corrente.sacar(100.00);
        corrente.exibirSaldo();

        System.out.println();

        poupanca.depositar(300.00);
        poupanca.sacar(150.00);
        poupanca.exibirSaldo();
    }
}