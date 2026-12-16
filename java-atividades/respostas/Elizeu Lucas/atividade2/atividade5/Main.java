public class Main {
    public static void main(String[] args) {
        ContaCorrente corrente = new ContaCorrente("Ana", 100, 5);
        ContaPoupanca poupanca = new ContaPoupanca("Lucas", 100, 0.005);

        corrente.depositar(50);
        corrente.sacar(30);
        corrente.exibirSaldo();
        corrente.depositar(0);
        corrente.depositar(-10);
        corrente.sacar(0);
        corrente.sacar(-10);
        corrente.sacar(115);
        corrente.exibirSaldo();
        corrente.sacar(110);
        corrente.exibirSaldo();
        corrente.sacar(1);
        System.out.println();
        poupanca.depositar(50);
        poupanca.sacar(30);
        poupanca.exibirSaldo();
        poupanca.depositar(0);
        poupanca.depositar(-10);
        poupanca.sacar(0);
        poupanca.sacar(-10);
        poupanca.sacar(121);
        poupanca.exibirSaldo();
        poupanca.sacar(120);
        poupanca.exibirSaldo();
        poupanca.sacar(1);
    }
}
