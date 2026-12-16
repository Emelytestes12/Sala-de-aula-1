public class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento;

    public ContaPoupanca(String titular, double saldo, double taxaRendimento) {
        super(titular, saldo);
        this.taxaRendimento = taxaRendimento;
    }

    public double getTaxaRendimento() { return taxaRendimento; }
    public void setTaxaRendimento(double taxaRendimento) { this.taxaRendimento = taxaRendimento; }

    @Override
    public boolean sacar(double valor) {
        // Sem cobrança de taxa
        if (super.sacar(valor)) {
            System.out.printf("Saque de R$ %.2f realizado (sem taxa).%n", valor);
            return true;
        }
        return false;
    }
}
