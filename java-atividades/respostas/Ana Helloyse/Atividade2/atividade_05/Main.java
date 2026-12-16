public class Main {
    public static void main(String[] args) {
        ContaCorrente corrente = new ContaCorrente("Maria Lima", 1000.00, 5.00);
        ContaPoupanca poupanca = new ContaPoupanca("João Pereira", 2000.00, 0.5);

        System.out.println("===== CONTA CORRENTE =====");
        corrente.exibirSaldo();
        corrente.depositar(500.00);
        corrente.sacar(200.00);     // desconta R$ 200,00 + taxa de R$ 5,00
        corrente.sacar(-10.00);     // valor negativo: não permitido
        corrente.sacar(5000.00);    // saldo insuficiente: não permitido
        corrente.exibirSaldo();

        System.out.println();
        System.out.println("===== CONTA POUPANÇA =====");
        poupanca.exibirSaldo();
        poupanca.depositar(300.00);
        poupanca.depositar(0.00);   // valor não positivo: não permitido
        poupanca.sacar(500.00);     // sem taxa
        poupanca.sacar(10000.00);   // saldo insuficiente: não permitido
        poupanca.exibirSaldo();
    }
}
