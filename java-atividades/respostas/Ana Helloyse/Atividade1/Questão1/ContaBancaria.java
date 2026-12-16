package Atividade1.Questão1;

public class ContaBancaria {
    
    String titular;
    int numeroConta;
    double saldo;

public void depositar(double valor) {
    saldo += valor;
}

public void sacar(double valor) {

    System.out.println("Saldo atual: R$ " + saldo);

    System.out.println("Tentando sacar R$ " + valor);

    if (saldo >= valor) {
        saldo -= valor;
        System.out.println("Saque de R$ " + valor + " realizado com sucesso.");
    } else {
        System.out.println("Saldo insuficiente para saque.");
    }
}

public void exibirSaldo() {
    System.out.println("Saldo atual: R$ " + saldo);

}

public static void main(String[] args) {

    ContaBancaria conta1 = new ContaBancaria();

    conta1.titular = "Ana Helloyse";
    conta1.numeroConta = 12345;
    conta1.saldo = 1000.0;

    conta1.depositar(500.0);
    conta1.sacar(200.0);
    conta1.exibirSaldo();
}

}