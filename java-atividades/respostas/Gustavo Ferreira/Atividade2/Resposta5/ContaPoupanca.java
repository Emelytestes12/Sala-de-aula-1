package Resposta5;

// ContaPoupanca.java
public class ContaPoupanca extends ContaBancaria {
    private double taxaJuros;

    public ContaPoupanca(String titular, double saldo, double taxaJuros) {
        super(titular, saldo);
        this.taxaJuros = Math.max(0.0, taxaJuros);
    }

    public double getTaxaJuros() {
        return taxaJuros;
    }

    public void setTaxaJuros(double taxaJuros) {
        if (taxaJuros >= 0.0) {
            this.taxaJuros = taxaJuros;
        }
    }

    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido. Informe um valor positivo.");
            return;
        }
        double totalDebito = valor + taxaJuros;
        if (totalDebito > getSaldo()) {
            System.out.printf("Saldo insuficiente para saque de R$ %.2f + taxa de R$ %.2f.%n", valor, taxaJuros);
            return;
        }
        setSaldo(getSaldo() - totalDebito);
        System.out.printf("Saque de R$ %.2f (taxa: R$ %.2f) realizado na Conta Poupança de %s.%n",
                valor, taxaJuros, getTitular());
    }
}
