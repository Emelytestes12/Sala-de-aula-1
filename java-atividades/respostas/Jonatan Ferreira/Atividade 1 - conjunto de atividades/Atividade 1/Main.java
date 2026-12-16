public class Main {
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria();
        conta1.titular = "Pedro";
        conta1.numeroConta = 1234;
        conta1.saldo = 5000.00;

        conta1.exibirSaldo();

conta1.depositar(200.00);

conta1.sacar(700.00);

conta1.sacar(6000.00);

conta1.depositar(-300.00);

conta1.exibirSaldo();
        
    }
}