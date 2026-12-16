package atividade05;

public class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento;

    public ContaPoupanca(String titular, double saldo, double taxaRendimento) {
        super(titular, saldo);
        this.taxaRendimento = taxaRendimento;
    }

    public double getTaxaRendimento() { return taxaRendimento; }
    public void setTaxaRendimento(double taxaRendimento) { this.taxaRendimento = taxaRendimento; }

    @Override
    public void sacar(double valor) {
        // Sem cobrança de taxa: reaproveita a regra de validação da superclasse
        super.sacar(valor);
    }

    @Override
    public void exibirSaldo() {
        super.exibirSaldo();
        System.out.println("Tipo: Conta Poupança (rendimento: " + taxaRendimento + "%)");
    }
}
