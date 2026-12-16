public class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento;

    public ContaPoupanca(String titular, double saldo, double taxaRendimento) {
        super(titular, saldo);
        this.taxaRendimento = taxaRendimento;
    }

    public double getTaxaRendimento() {
        return taxaRendimento;
    }

    public void setTaxaRendimento(double taxaRendimento) {
        this.taxaRendimento = taxaRendimento;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Saque inválido: o valor deve ser positivo.");
            return;
        }
        if (valor > getSaldo()) {
            System.out.println("Saldo insuficiente para sacar R$ " + String.format("%.2f", valor) + ".");
            return;
        }
        setSaldo(getSaldo() - valor);
        System.out.println("Saque de R$ " + String.format("%.2f", valor) + " realizado (sem taxa).");
    }

    @Override
    public void exibirSaldo() {
        super.exibirSaldo();
        System.out.println("Taxa de rendimento: " + taxaRendimento + "% ao mês");
    }
}
