public class ContaBancaria {

    String titular;
    int numeroConta;
    double saldo;

    void depositar(double valor) { 
        if (valor > 0) {
            saldo = saldo + valor;
            System.out.println("Depósito de R$ " + valor + " realizado.");
        } else {
            System.out.println("Valor de depósito inválido.");
        }
    }

    void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido.");
        } else if (valor > saldo) {
            System.out.println("Saldo insuficiente para sacar R$ " + valor + ".");
        } else {
            saldo = saldo - valor;
            System.out.println("Saque de R$ " + valor + " realizado.");
        }
    }

    void exibirSaldo() {
        System.out.println("Titular: " + titular);
        System.out.println("Conta: " + numeroConta);
        System.out.println("Saldo atual: R$ " + saldo);
    }

    public static void main(String[] args) { 
        ContaBancaria conta1 = new ContaBancaria();

        conta1.titular = "Ana Luiza";
        conta1.numeroConta = 123456;
        conta1.saldo = 0;

        conta1.depositar(100);
        conta1.sacar(20);
        conta1.sacar(2000);
        conta1.exibirSaldo();
    }
}