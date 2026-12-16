package Atividade5;

public class ContaCorrente extends ContaBancaria {
    private double taxaSaque;

    public ContaCorrente(String titular, double saldo, double taxaSaque) {
        super(titular, saldo);
        this.taxaSaque = taxaSaque;
    }

    public double getTaxaSaque() {
        return this.taxaSaque;
    }

    public void setTaxaSaque(double taxaSaque) {
        this.taxaSaque = taxaSaque;
    }

    @Override
    public void sacar(double valor) {
        double total = valor + this.taxaSaque;
        if (valor <= 0) {
            System.out.println("Invalidado. O valor do saque deve ser positivo.");
        } else if (total > getSaldo()) {
            System.out.println("Invalidado. O valor solicitado mais a taxa excede o valor no saldo.");
        } else {
            setSaldo(getSaldo() - total);
            System.out.println("Saque de R$" + valor + " realizado (taxa de R$" + this.taxaSaque + ").");
        }
    }
}
