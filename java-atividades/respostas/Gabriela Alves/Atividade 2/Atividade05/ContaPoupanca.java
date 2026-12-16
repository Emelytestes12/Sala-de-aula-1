public class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento;

    public ContaPoupanca(String titular, double saldoInicial, double taxaRendimento) {
        super(titular, saldoInicial);
        this.taxaRendimento = Math.max(0, taxaRendimento);
    }

    public double getTaxaRendimento() { return taxaRendimento; }

    @Override
    public void sacar(double valor) {
        if (valor > 0 && valor <= getSaldo()) {
            super.sacar(valor);
        } else {
            System.out.println("Saque inválido ou saldo insuficiente.");
        }
    }
}
