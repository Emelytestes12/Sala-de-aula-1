public class ContaBancaria {
    private String titular; private double saldo;
    public ContaBancaria(String titular, double saldo) { this.titular = titular; this.saldo = saldo; }
    public String getTitular() { return titular; }
    public double getSaldo() { return saldo; }
    protected void setSaldo(double saldo) { if (saldo >= 0) this.saldo = saldo; }
    public void depositar(double valor) {
        if (valor <= 0) { System.out.println("Valor de depósito inválido."); return; }
        saldo += valor;
    }
    public void sacar(double valor) {
        if (valor <= 0 || valor > saldo) { System.out.println("Saque inválido."); return; }
        saldo -= valor;
    }
    public void exibirSaldo() { System.out.printf("%s - Saldo: R$ %.2f%n", titular, saldo); }
}
