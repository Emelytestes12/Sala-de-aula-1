public class ContaCorrente extends ContaBancaria {
    private double taxaSaque;

    public ContaCorrente(String titular, double saldoInicial, double taxaSaque) {
        super(titular, saldoInicial);
        this.taxaSaque = Math.max(0, taxaSaque);
    }

    public double getTaxaSaque() { return taxaSaque; }

    @Override
    public void sacar(double valor) {
        double total = valor + taxaSaque;
        if (valor > 0 && total <= getSaldo()) {
            super.sacar(total);
            System.out.printf("Taxa de saque: R$ %.2f%n", taxaSaque);
        } else {
            System.out.println("Saque inválido ou saldo insuficiente para valor + taxa.");
        }
    }
}
