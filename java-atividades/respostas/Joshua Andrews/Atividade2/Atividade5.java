public class Atividade5 {

    public static void main(String[] args) {

        ContaCorrente conta1 = new ContaCorrente("Joao", 1000, 5);

        ContaPoupanca conta2 = new ContaPoupanca("Maria", 1500, 0.05);

        System.out.println("=== CONTA CORRENTE ===");

        conta1.depositar(500);
        conta1.sacar(200);
        conta1.exibirSaldo();

        System.out.println();

        System.out.println("=== CONTA POUPANCA ===");

        conta2.depositar(500);
        conta2.sacar(200);
        conta2.exibirSaldo();

    }
}

class ContaBancaria {

    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public void depositar(double valor) {

        if (valor > 0) {
            saldo = saldo + valor;
            System.out.println("Deposito realizado com sucesso!");
        } else {
            System.out.println("Valor de deposito invalido.");
        }
    }

    public void sacar(double valor) {

        if (valor <= 0) {
            System.out.println("Valor de saque invalido.");
        } else if (saldo >= valor) {
            saldo = saldo - valor;
            System.out.println("Saque realizado com sucesso!");
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }

    public void exibirSaldo() {
        System.out.println("Titular: " + titular);
        System.out.println("Saldo atual: R$ " + saldo);
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getTitular() {
        return titular;
    }
}

class ContaCorrente extends ContaBancaria {

    private double taxaSaque;

    public ContaCorrente(String titular, double saldo, double taxaSaque) {
        super(titular, saldo);
        this.taxaSaque = taxaSaque;
    }

    @Override
    public void sacar(double valor) {

        if (valor <= 0) {
            System.out.println("Valor de saque invalido.");
        } else if (getSaldo() >= valor + taxaSaque) {
            setSaldo(getSaldo() - valor - taxaSaque);
            System.out.println("Saque realizado com sucesso!");
            System.out.println("Taxa de saque: R$ " + taxaSaque);
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }
}

class ContaPoupanca extends ContaBancaria {

    private double taxaRendimento;

    public ContaPoupanca(String titular, double saldo, double taxaRendimento) {
        super(titular, saldo);
        this.taxaRendimento = taxaRendimento;
    }

    @Override
    public void sacar(double valor) {

        if (valor <= 0) {
            System.out.println("Valor de saque invalido.");
        } else if (getSaldo() >= valor) {
            setSaldo(getSaldo() - valor);
            System.out.println("Saque realizado com sucesso!");
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }
}