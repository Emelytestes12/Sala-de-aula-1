public class Main {
    public static void main(String[] args) {
        ContaCorrente corrente = new ContaCorrente("Mariana", 1000.00, 5.00);
        ContaPoupanca poupanca = new ContaPoupanca("Pedro", 800.00, 0.5);

        corrente.depositar(200.00);
        corrente.sacar(100.00);
        corrente.exibirSaldo();

        poupanca.depositar(150.00);
        poupanca.sacar(100.00);
        poupanca.exibirSaldo();
    }
}
