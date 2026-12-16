package Atividade5;

public class Main {
    public static void main(String[] args) {
        ContaCorrente corrente1 = new ContaCorrente("Pablo", 1000.00, 5.00);
        corrente1.exibirSaldo();
        corrente1.depositar(500.00);
        corrente1.sacar(200.00);
        corrente1.sacar(2000.00);
        corrente1.depositar(-50.00);
        corrente1.exibirSaldo();

        System.out.println();

        ContaPoupanca poupanca1 = new ContaPoupanca("Marina", 3000.00, 0.5);
        poupanca1.exibirSaldo();
        poupanca1.depositar(1000.00);
        poupanca1.sacar(500.00);
        poupanca1.sacar(-10.00);
        poupanca1.exibirSaldo();
    }
}
