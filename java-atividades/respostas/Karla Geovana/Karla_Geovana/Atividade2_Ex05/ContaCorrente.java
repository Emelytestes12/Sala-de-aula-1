public class ContaCorrente extends ContaBancaria {
    private double taxaSaque;

    public ContaCorrente(String titular, double saldo, double taxaSaque) {
        super(titular, saldo);
        this.taxaSaque = taxaSaque;
    }

    @Override
    public void sacar(double valor) {
        double total = valor + taxaSaque;
        if (valor > 0 && total <= getSaldo()) {
            setSaldo(getSaldo() - total);
        } else {
            System.out.println("Saque inválido ou saldo insuficiente!");
        }
    }
}
