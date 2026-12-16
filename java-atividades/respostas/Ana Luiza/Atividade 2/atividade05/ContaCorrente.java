package atividade05;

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
        double total = valor + taxaSaque;
        if (valor <= 0) {
            System.out.println("Saque inválido: o valor deve ser positivo.");
        } else if (total > getSaldo()) {
            System.out.println("Saque negado: saldo insuficiente (valor + taxa de R$ "
                    + String.format("%.2f", taxaSaque) + ").");
        } else {
            setSaldo(getSaldo() - total);
            System.out.println("Saque de R$ " + String.format("%.2f", valor)
                    + " realizado com taxa de R$ " + String.format("%.2f", taxaSaque) + ".");
        }
    }

    @Override
    public void exibirSaldo() {
        super.exibirSaldo();
        System.out.println("Tipo: Conta Corrente (taxa de saque: R$ " + String.format("%.2f", taxaSaque) + ")");
    }
}
