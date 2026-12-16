package Resposta5;

// ContaCorrente.java
public class ContaCorrente extends ContaBancaria {
    private double taxaSaque;

    public ContaCorrente(String titular, double saldo, double taxaSaque) {
        super(titular, saldo);
        this.taxaSaque = Math.max(0.0, taxaSaque);
    }

    public double getTaxaSaque() {
        return taxaSaque;
    }

    public void setTaxaSaque(double taxaSaque) {
        if (taxaSaque >= 0.0) {
            this.taxaSaque = taxaSaque;
        }
    }

    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido. Informe um valor positivo.");
            return;
        }
        double totalDebito = valor + taxaSaque;
        if (totalDebito > getSaldo()) {
            System.out.printf("Saldo insuficiente para saque de R$ %.2f + taxa de R$ %.2f.%n", valor, taxaSaque);
            return;
        }
        setSaldo(getSaldo() - totalDebito);
        System.out.printf("Saque de R$ %.2f (taxa: R$ %.2f) realizado na Conta Corrente de %s.%n",
                valor, taxaSaque, getTitular());
    }
}
