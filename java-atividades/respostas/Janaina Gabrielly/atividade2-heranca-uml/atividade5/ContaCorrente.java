public class ContaCorrente extends ContaBancaria {
    private double taxaSaque;

    public ContaCorrente(String titular, double saldo, double taxaSaque) {
        super(titular, saldo);
        this.taxaSaque = taxaSaque;
    }

    public double getTaxaSaque() {
        return taxaSaque;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido");
        } else if (valor + taxaSaque > getSaldo()) {
            System.out.println("Saldo insuficiente (saque + taxa)");
        } else {
            // desconta o valor e a taxa
            setSaldo(getSaldo() - valor - taxaSaque);
            System.out.println("Saque de " + valor + " realizado, taxa de " + taxaSaque);
        }
    }
}
