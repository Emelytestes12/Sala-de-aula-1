public class ContaCorrente extends ContaBancaria {
    private double taxaSaque;
    public ContaCorrente(String titular, double saldo, double taxaSaque) { super(titular, saldo); this.taxaSaque = taxaSaque; }
    public double getTaxaSaque() { return taxaSaque; }
    @Override public void sacar(double valor) {
        if (valor <= 0 || valor + taxaSaque > getSaldo()) { System.out.println("Saque inválido."); return; }
        setSaldo(getSaldo() - valor - taxaSaque);
    }
}
