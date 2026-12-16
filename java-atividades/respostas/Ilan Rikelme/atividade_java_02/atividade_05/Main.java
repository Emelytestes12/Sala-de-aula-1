public class Main {
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente("Maria Silva", 1000.00, 5.00);
        ContaPoupanca cp = new ContaPoupanca("João Pereira", 2000.00, 0.005);

        System.out.println("--- Conta Corrente ---");
        cc.depositar(500.00);
        cc.sacar(200.00);
        cc.sacar(5000.00);   // saldo insuficiente
        cc.depositar(-10.00); // valor inválido
        cc.exibirSaldo();

        System.out.println();
        System.out.println("--- Conta Poupança ---");
        cp.depositar(300.00);
        cp.sacar(400.00);
        cp.sacar(-50.00);    // valor inválido
        cp.exibirSaldo();
    }
}
