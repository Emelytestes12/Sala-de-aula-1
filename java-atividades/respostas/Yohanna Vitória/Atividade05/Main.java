public class Main {
    public static void main(String[] args) {
        System.out.println("=== Conta Corrente ===");
        ContaCorrente cc = new ContaCorrente("João Silva", 1000.00, 2.50);
        cc.exibirSaldo();
        cc.depositar(500.00);
        cc.sacar(200.00);
        cc.exibirSaldo();
        System.out.println();

        System.out.println("=== Conta Poupança ===");
        ContaPoupanca cp = new ContaPoupanca("Maria Souza", 2000.00, 0.5);
        cp.exibirSaldo();
        cp.depositar(300.00);
        cp.sacar(400.00);
        cp.exibirSaldo();
    }
}
