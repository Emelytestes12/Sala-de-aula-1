public class ContaBancaria {
    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldo) {
        this.titular = titular;
        if (!Double.isFinite(saldo) || saldo < 0) {
            throw new IllegalArgumentException("saldo inválido");
        }
        this.saldo = saldo;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if (valor > 0 && Double.isFinite(valor) && Double.isFinite(saldo + valor)) {
            saldo += valor;
        } else {
            System.out.println("Depósito inválido!");
        }
    }

    public void sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
        } else {
            System.out.println("Saque inválido ou saldo insuficiente!");
        }
    }

    public void exibirSaldo() {
        System.out.printf("%s - Saldo: R$ %.2f%n", titular, saldo);
    }
}
