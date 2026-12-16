public class ContaCorrente extends ContaBancaria {
    private double taxaSaque;

    public ContaCorrente(String titular, double saldoInicial, double taxaSaque) {
        super(titular, saldoInicial);
        this.taxaSaque = taxaSaque;
    }

    @Override
    public boolean sacar(double valor) {
        double valorTotal = valor + taxaSaque;
        if (valor > 0 && valorTotal <= getSaldo()) {
            setSaldo(getSaldo() - valorTotal);
            System.out.printf("Saque de R$ %.2f + taxa de R$ %.2f realizado.%n", valor, taxaSaque);
            return true;
        }
        System.out.println("Saldo insuficiente ou valor inválido!");
        return false;
    }
}
