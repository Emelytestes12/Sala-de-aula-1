package Atividade5;

public class ContaBancaria {
    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldo) {
        this.titular = titular;
        if (saldo < 0) {
            this.saldo = 0;
        } else {
            this.saldo = saldo;
        }
    }

    public String getTitular() {
        return this.titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return this.saldo;
    }

    protected void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Invalidado. O valor do deposito deve ser positivo.");
        } else {
            this.saldo += valor;
            System.out.println("Deposito de R$" + valor + " realizado.");
        }
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Invalidado. O valor do saque deve ser positivo.");
        } else if (valor > this.saldo) {
            System.out.println("Invalidado. O valor solicitado excede o valor no saldo.");
        } else {
            this.saldo -= valor;
            System.out.println("Saque de R$" + valor + " realizado.");
        }
    }

    public void exibirSaldo() {
        System.out.println("Titular: " + this.titular);
        System.out.println("Valor atual do saldo: R$" + this.saldo);
    }
}
