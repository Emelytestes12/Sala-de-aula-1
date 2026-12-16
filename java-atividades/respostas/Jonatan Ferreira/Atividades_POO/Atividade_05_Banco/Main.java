public class Main {
    public static void main(String[] args) {
        ContaCorrente corrente = new ContaCorrente("Ana", 1000, 5);
        corrente.depositar(200);
        corrente.sacar(100);
        corrente.exibirSaldo();
        corrente.sacar(2000);
        corrente.depositar(-10);
        corrente.sacar(0);
        corrente.exibirSaldo();
        System.out.println();

        ContaPoupanca poupanca = new ContaPoupanca("Pedro", 500, 0.005);
        poupanca.depositar(100);
        poupanca.sacar(50);
        poupanca.exibirSaldo();
        poupanca.sacar(-10);
        poupanca.exibirSaldo();
        System.out.println();

    }
}
