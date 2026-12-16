public class ContaCorrente extends ContaBancaria {
    private double taxaSaque;

    public ContaCorrente(String titular, double saldo, double taxaSaque) {
        super(titular, saldo);
        if (!Double.isFinite(taxaSaque) || taxaSaque < 0) {
            throw new IllegalArgumentException("taxaSaque inválido");
        }
        this.taxaSaque = taxaSaque;
    }

    public double getTaxaSaque() {
        return taxaSaque;
    }

    @Override
    public void sacar(double valor) {
        if (valor > 0) {
            super.sacar(valor + taxaSaque);
        } else {
            System.out.println("Saque inválido!");
        }
    }
}
