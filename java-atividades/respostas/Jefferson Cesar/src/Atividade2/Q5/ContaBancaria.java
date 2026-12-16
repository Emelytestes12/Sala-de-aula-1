public class ContaBancaria {
    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldoInicial) {
        if (saldoInicial < 0) throw new IllegalArgumentException("Saldo inicial não pode ser negativo.");
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("O depósito deve ser positivo.");
            return;
        }
        saldo += valor;
    }

    public void sacar(double valor) {
        if (valor <= 0 || valor > saldo) {
            System.out.println("Saque inválido ou saldo insuficiente.");
            return;
        }
        saldo -= valor;
    }

    public void exibirSaldo() {
        System.out.printf("Titular: %s | Saldo: R$ %.2f%n", titular, saldo);
    }

    protected double getSaldo() { return saldo; }
    protected void setSaldo(double saldo) { this.saldo = saldo; }
}
