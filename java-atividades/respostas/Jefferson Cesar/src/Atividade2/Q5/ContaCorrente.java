public class ContaCorrente extends ContaBancaria {
    private double taxaSaque;

    public ContaCorrente(String titular, double saldoInicial, double taxaSaque) {
        super(titular, saldoInicial);
        if (taxaSaque < 0) throw new IllegalArgumentException("Taxa não pode ser negativa.");
        this.taxaSaque = taxaSaque;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("O saque deve ser positivo.");
            return;
        }
        double total = valor + taxaSaque;
        if (total > getSaldo()) {
            System.out.println("Saldo insuficiente para o saque e a taxa.");
            return;
        }
        setSaldo(getSaldo() - total);
    }
}
