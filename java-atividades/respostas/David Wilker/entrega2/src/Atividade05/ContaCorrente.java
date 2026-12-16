package Atividade05;
public class ContaCorrente extends ContaBancaria {
    private double taxaSaque;

    public ContaCorrente(String titular, double saldo, double taxaSaque) {
        super(titular, saldo);
        this.taxaSaque = taxaSaque;
    }

    public double getTaxaSaque() {
        return taxaSaque;
    }
    public void setTaxaSaque(double taxaSaque) {
        this.taxaSaque = taxaSaque;
    }

    @Override
    public void sacar(double valor) {
        double totalDesconto = valor + taxaSaque;
        if (valor > 0 && getSaldo() >= totalDesconto) {
            setSaldo(getSaldo() - totalDesconto);
            System.out.println("Saque CC de R$ " + valor + " (Taxa: R$ " + taxaSaque + ") realizado.");
        } else {
            System.out.println("Saldo insuficiente para saque + taxa ou valor inválido.");
        }
    }
}
