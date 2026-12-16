public class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento;

    public ContaPoupanca(String titular, double saldo, double taxaRendimento) {
        super(titular, saldo);
        this.taxaRendimento = taxaRendimento;
    }

    public double getTaxaRendimento() {
        return taxaRendimento;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido");
        } else if (valor > getSaldo()) {
            System.out.println("Saldo insuficiente");
        } else {
            // sem taxa
            setSaldo(getSaldo() - valor);
            System.out.println("Saque de " + valor + " realizado sem taxa");
        }
    }
}
