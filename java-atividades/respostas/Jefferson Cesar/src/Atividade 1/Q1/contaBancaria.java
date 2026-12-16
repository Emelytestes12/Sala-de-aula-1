public class ContaBancaria {
    private String titular;
    private int numeroConta;
    private double saldo;

    public ContaBancaria() {
        this.titular = "Sem titular";
        this.numeroConta = 0;
        this.saldo = 0.0;
    }

    public ContaBancaria(String titular, int numeroConta, double saldo) {
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = saldo;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Deposito realizado.");
        } else {
            System.out.println("Informe um valor valido.");
        }
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Informe um valor valido.");
        } else if (valor > saldo) {
            System.out.println("Saldo insuficiente.");
        } else {
            saldo -= valor;
            System.out.println("Saque realizado.");
        }
    }

    public void exibirSaldo() {
        System.out.printf("Titular: %s%nConta: %d%nSaldo: R$ %.2f%n",
                titular, numeroConta, saldo);
    }
}
