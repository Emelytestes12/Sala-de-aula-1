package atividade01_ContaBancaria;

public class ContaBancaria {
    private String titular;
    private String numeroConta;
    private double saldo;

    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de depósito inválido.");
            return;
        }
        saldo += valor;
        System.out.printf("Depósito de R$ %.2f realizado.%n", valor);
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido.");
        } else if (valor > saldo) {
            System.out.println("Saldo insuficiente para saque de R$ " + String.format("%.2f", valor) + ".");
        } else {
            saldo -= valor;
            System.out.printf("Saque de R$ %.2f realizado.%n", valor);
        }
    }

    public void exibirSaldo() {
        System.out.println("Titular: " + titular + " | Conta: " + numeroConta);
        System.out.printf("Saldo atual: R$ %.2f%n", saldo);
    }

    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria();
        conta1.titular = "Maria Silva";
        conta1.numeroConta = "12345-6";
        conta1.saldo = 0;

        conta1.depositar(1000);
        conta1.sacar(250.50);
        conta1.sacar(5000);
        conta1.exibirSaldo();
    }
}
