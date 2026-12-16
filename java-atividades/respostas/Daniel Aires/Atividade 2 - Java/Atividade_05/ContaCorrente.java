public class ContaCorrente extends ContaBancaria {
    private double taxaSaque;

    public ContaCorrente(String titular, double saldo, double taxaSaque) {
        super(titular, saldo);
        this.taxaSaque = taxaSaque;
    }

    public double getTaxaSaque() { return taxaSaque; }
    public void setTaxaSaque(double taxaSaque) { this.taxaSaque = taxaSaque; }

    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque deve ser positivo.");
            return;
        }
        double totalDesconto = valor + taxaSaque;
        if (totalDesconto <= getSaldo()) {
            setSaldo(getSaldo() - totalDesconto);
            System.out.printf("Saque de R$ %.2f (taxa R$ %.2f) realizado na Conta Corrente.%n", valor, taxaSaque);
        } else {
            System.out.println("Saldo insuficiente na Conta Corrente (valor + taxa excede o saldo).");
        }
    }
}