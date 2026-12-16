//Atividade 5 — Sistema Bancário

class ContaBancaria {
    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo >= 0 ? saldo : 0; // saldo nunca negativo
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo = saldo + valor;
            System.out.printf("Depósito de R$ %.2f realizado.%n", valor);
        } else {
            System.out.println("O valor do depósito deve ser positivo.");
        }
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("O valor do saque deve ser positivo.");
        } else if (valor > saldo) {
            System.out.println("Saldo insuficiente.");
        } else {
            debitar(valor);
            System.out.printf("Saque de R$ %.2f realizado.%n", valor);
        }
    }

    // Permite que as subclasses descontem do saldo sem expor o atributo
    protected void debitar(double valor) {
        saldo = saldo - valor;
    }

    public void exibirSaldo() {
        System.out.println("Titular: " + titular);
        System.out.printf("Saldo: R$ %.2f%n", saldo);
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
        double total = valor + taxaSaque;
        if (valor <= 0) {
            System.out.println("O valor do saque deve ser positivo.");
        } else if (total > getSaldo()) {
            System.out.printf("Saldo insuficiente (saque + taxa de R$ %.2f).%n", taxaSaque);
        } else {
            debitar(total);
            System.out.printf("Saque de R$ %.2f realizado. Taxa cobrada: R$ %.2f%n", valor, taxaSaque);
        }
    }

    @Override
    public void exibirSaldo() {
        System.out.println("Tipo: Conta Corrente");
        super.exibirSaldo();
        System.out.printf("Taxa de saque: R$ %.2f%n", taxaSaque);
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
        System.out.println("Conta poupança: saque sem taxa.");
        super.sacar(valor);
    }

    @Override
    public void exibirSaldo() {
        System.out.println("Tipo: Conta Poupança");
        super.exibirSaldo();
        System.out.println("Taxa de rendimento: " + taxaRendimento + "%");
    }
}

public class Atividade5 {
    public static void main(String[] args) {
        ContaCorrente corrente = new ContaCorrente("João Pedro", 1000, 5);
        ContaPoupanca poupanca = new ContaPoupanca("Maria Clara", 2000, 0.5);

        corrente.depositar(500);
        corrente.sacar(200);
        corrente.sacar(5000); // saldo insuficiente
        corrente.exibirSaldo();
        System.out.println("-----------------------");

        poupanca.depositar(300);
        poupanca.sacar(1000);
        poupanca.sacar(-50); // valor inválido
        poupanca.exibirSaldo();
    }
}