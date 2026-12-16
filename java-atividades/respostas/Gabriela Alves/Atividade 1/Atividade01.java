public class Atividade01 {

    static class ContaBancaria {
        String titular;
        int numeroConta;
        double saldo;

        void depositar(double valor) {
            if (valor > 0) {
                saldo += valor;
                System.out.println("Depósito realizado!");
            } else {
                System.out.println("Valor inválido!");
            }
        }

        void sacar(double valor) {
            if (valor > 0 && valor <= saldo) {
                saldo -= valor;
                System.out.println("Saque realizado!");
            } else {
                System.out.println("Saldo insuficiente ou valor inválido!");
            }
        }

        void exibirSaldo() {
            System.out.println("Titular: " + titular);
            System.out.println("Número da conta: " + numeroConta);
            System.out.println("Saldo: R$ " + saldo);
        }
    }

    public static void main(String[] args) {

        ContaBancaria conta1 = new ContaBancaria();

        conta1.titular = "Maria";
        conta1.numeroConta = 12345;
        conta1.saldo = 1000;

        conta1.exibirSaldo();

        conta1.depositar(500);
        conta1.sacar(200);

        System.out.println("\nSaldo atualizado:");
        conta1.exibirSaldo();
    }
}