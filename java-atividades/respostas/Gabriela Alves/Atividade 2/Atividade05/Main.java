public class Main {
    public static void main(String[] args) {
        ContaCorrente corrente = new ContaCorrente("Mariana", 1000.00, 5.00);
        ContaPoupanca poupanca = new ContaPoupanca("João", 1500.00, 0.02);

        System.out.println("=== CONTA CORRENTE ===");
        corrente.depositar(200.00);
        corrente.sacar(100.00);
        corrente.exibirSaldo();

        System.out.println("\n=== CONTA POUPANÇA ===");
        poupanca.depositar(300.00);
        poupanca.sacar(100.00);
        poupanca.exibirSaldo();
    }
}
