public class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento;
    public ContaPoupanca(String titular, double saldo, double taxaRendimento) { super(titular, saldo); this.taxaRendimento = taxaRendimento; }
    public double getTaxaRendimento() { return taxaRendimento; }
    @Override public void sacar(double valor) {
        if (valor <= 0 || valor > getSaldo()) { System.out.println("Saque inválido."); return; }
        setSaldo(getSaldo() - valor);
    }
}
