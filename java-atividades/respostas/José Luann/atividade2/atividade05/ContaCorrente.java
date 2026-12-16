public class ContaCorrente extends ContaBancaria {
    private double taxaSaque;

    public ContaCorrente(String titular, double saldo, double taxaSaque) {
        super(titular, saldo);
        this.taxaSaque = taxaSaque;
    }

    public double getTaxaSaque() { return taxaSaque; }
    public void setTaxaSaque(double taxaSaque) { this.taxaSaque = taxaSaque; }

    @Override
    public boolean sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Saque inválido: o valor deve ser positivo.");
            return false;
        }
        // valor do saque + taxa fixa; super.sacar() garante que o saldo não fique negativo
        if (super.sacar(valor + taxaSaque)) {
            System.out.printf("Saque de R$ %.2f realizado (taxa de R$ %.2f cobrada).%n", valor, taxaSaque);
            return true;
        }
        return false;
    }
}
