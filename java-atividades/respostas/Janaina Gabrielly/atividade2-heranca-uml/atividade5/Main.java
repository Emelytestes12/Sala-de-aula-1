public class Main {
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente("Maria", 1000, 2.5);
        ContaPoupanca cp = new ContaPoupanca("Joao", 500, 0.5);

        System.out.println("Conta corrente");
        cc.depositar(200);
        cc.sacar(300);
        cc.sacar(5000);
        cc.exibirSaldo();

        System.out.println();
        System.out.println("Conta poupanca");
        cp.depositar(100);
        cp.sacar(250);
        cp.sacar(-10);
        cp.exibirSaldo();
    }
}
