public class Main {
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente("Ana", 1000, 5);
        ContaPoupanca cp = new ContaPoupanca("Bruno", 500, 0.005);
        cc.depositar(200); cc.sacar(300); cc.exibirSaldo();
        cp.depositar(100); cp.sacar(700); cp.sacar(200); cp.exibirSaldo();
    }
}
