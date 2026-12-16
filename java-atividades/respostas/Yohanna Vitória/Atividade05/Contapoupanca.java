public class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento;

    public ContaPoupanca(String titular, double saldoInicial, double taxaRendimento) {
        super(titular, saldoInicial);
        this.taxaRendimento = taxaRendimento;
    }

    @Override
    public boolean sacar(double valor) {
        return super.sacar(valor); // Sem taxa
    }

    public void aplicarRendimento() {
        double rendimento = getSaldo() * taxaRendimento / 100;
        setSaldo(getSaldo() + rendimento);
        System.out.printf("Rendimento aplicado: R$ %.2f%n", rendimento);
    }
}
