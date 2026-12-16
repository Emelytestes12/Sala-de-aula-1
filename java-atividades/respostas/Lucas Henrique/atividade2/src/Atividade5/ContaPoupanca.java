package Atividade5;

public class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento;

    public ContaPoupanca(String titular, double saldo, double taxaRendimento) {
        super(titular, saldo);
        this.taxaRendimento = taxaRendimento;
    }

    public double getTaxaRendimento() {
        return this.taxaRendimento;
    }

    public void setTaxaRendimento(double taxaRendimento) {
        this.taxaRendimento = taxaRendimento;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Invalidado. O valor do saque deve ser positivo.");
        } else if (valor > getSaldo()) {
            System.out.println("Invalidado. O valor solicitado excede o valor no saldo.");
        } else {
            setSaldo(getSaldo() - valor);
            System.out.println("Saque de R$" + valor + " realizado (sem taxa).");
        }
    }

    @Override
    public void exibirSaldo() {
        super.exibirSaldo();
        System.out.println("Taxa de rendimento: " + this.taxaRendimento + "%");
    }
}
