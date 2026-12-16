public class Main {
    public static void main(String[] args) {
        ContaCorrente corrente = new ContaCorrente("João Pereira", 1000.00, 2.50);
        ContaPoupanca poupanca = new ContaPoupanca("Maria Lima", 2000.00, 0.005);

        System.out.println("=== Conta Corrente ===");
        corrente.exibirSaldo();
        corrente.depositar(500.00);
        corrente.sacar(300.00);
        corrente.sacar(5000.00);   // saldo insuficiente
        corrente.depositar(-50);   // valor inválido
        corrente.exibirSaldo();

        System.out.println();
        System.out.println("=== Conta Poupança ===");
        poupanca.exibirSaldo();
        poupanca.depositar(700.00);
        poupanca.sacar(400.00);
        poupanca.sacar(-10);       // valor inválido
        poupanca.exibirSaldo();
    }
}
