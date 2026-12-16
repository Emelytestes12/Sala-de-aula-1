public class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento;

    public ContaPoupanca(String titular, double saldoInicial, double taxaRendimento) {
        super(titular, saldoInicial);
        if (taxaRendimento < 0) throw new IllegalArgumentException("Taxa não pode ser negativa.");
        this.taxaRendimento = taxaRendimento;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= 0 || valor > getSaldo()) {
            System.out.println("Saque inválido ou saldo insuficiente.");
            return;
        }
        setSaldo(getSaldo() - valor);
    }
}
