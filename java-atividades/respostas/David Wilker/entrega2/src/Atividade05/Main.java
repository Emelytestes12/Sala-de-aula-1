package Atividade05;
public class Main {
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente("Mariana", 1000.0, 5.0);
        ContaPoupanca cp = new ContaPoupanca("João", 500.0, 0.005);

        cc.depositar(200.0);
        cc.sacar(100.0);
        cc.exibirSaldo();

        cp.depositar(300.0);
        cp.sacar(150.0);
        cp.exibirSaldo();
    }
}
