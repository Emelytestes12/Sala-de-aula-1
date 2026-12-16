package ContaBancaria;

public class Main {
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria();
        conta1.titular = "Pablo";
        conta1.saldo = 2000.00;
        conta1.numeroConta = 2388242;

        conta1.depositar();
        conta1.exibirSaldo();

        conta1.sacar();
        conta1.exibirSaldo();
    }
}
