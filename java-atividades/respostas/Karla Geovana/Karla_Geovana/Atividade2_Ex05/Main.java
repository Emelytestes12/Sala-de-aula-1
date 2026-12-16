public class Main {
    public static void main(String[] args) {
        ContaCorrente corrente = new ContaCorrente("Ana", 500, 5);
        ContaPoupanca poupanca = new ContaPoupanca("Bia", 800, 0.5);

        corrente.depositar(200);
        corrente.sacar(100);
        corrente.exibirSaldo();

        poupanca.depositar(100);
        poupanca.sacar(300);
        poupanca.exibirSaldo();
    }
}
