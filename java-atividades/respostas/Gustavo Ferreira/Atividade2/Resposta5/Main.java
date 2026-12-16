package Resposta5;

// Main.java
public class Main {
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente("Ana Paula", 1000.00, 5.00);
        ContaPoupanca cp = new ContaPoupanca("Carlos Eduardo", 1500.00, 0.5);

        System.out.println("=== Conta Corrente ===");
        cc.exibirSaldo();
        cc.depositar(250.00);
        cc.sacar(300.00);
        cc.sacar(2000.00); // Tentativa acima do saldo (não permite saldo negativo)
        cc.exibirSaldo();

        System.out.println("\n=== Conta Poupança ===");
        cp.exibirSaldo();
        cp.depositar(400.00);
        cp.sacar(500.00);
        cp.depositar(-50.00); // Valor inválido
        cp.exibirSaldo();
    }
}
