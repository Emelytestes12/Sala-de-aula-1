package atividade05_sistema_bancario;

public class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento;

    public ContaPoupanca(String titular, double saldo, double taxaRendimento) {
        super(titular, saldo);
        this.taxaRendimento = taxaRendimento;
    }

    public double getTaxaRendimento() {
        return taxaRendimento;
    }

    public void setTaxaRendimento(double taxaRendimento) {
        this.taxaRendimento = taxaRendimento;
    }

    @Override
    public void sacar(double valor) {
        // saque sem cobrança de taxa
        super.sacar(valor);
    }

    @Override
    public void exibirSaldo() {
        System.out.println("Tipo: Conta Poupança");
        super.exibirSaldo();
        System.out.printf("Taxa de rendimento: %.2f%%%n", taxaRendimento * 100);
    }
}
