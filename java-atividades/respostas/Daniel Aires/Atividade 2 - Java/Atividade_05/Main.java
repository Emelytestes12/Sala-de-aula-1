public class Main {
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente("Ana Paula", 1000.00, 5.00);
        ContaPoupanca cp = new ContaPoupanca("João Pedro", 1500.00, 0.005);

        cc.depositar(200.00);
        cc.sacar(300.00);
        cc.exibirSaldo();

        cp.depositar(500.00);
        cp.sacar(400.00);
        cp.exibirSaldo();
    }
}