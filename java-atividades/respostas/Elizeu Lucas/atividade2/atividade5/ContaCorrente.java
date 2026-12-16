public class ContaCorrente extends ContaBancaria {
    private double taxaSaque;

    public ContaCorrente(String titular, double saldo, double taxaSaque) {
        super(titular, saldo);
        if (taxaSaque >= 0) {
            this.taxaSaque = taxaSaque;
        } else {
            this.taxaSaque = 0;
        }
    }

    public double getTaxaSaque() {
        return taxaSaque;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido.");
        } else {
            super.sacar(valor + taxaSaque);
        }
    }
}
