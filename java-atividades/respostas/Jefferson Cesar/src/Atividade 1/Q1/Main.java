public class Main {
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria("Maria", 1234, 500.0);
        conta1.exibirSaldo();
        conta1.depositar(200.0);
        conta1.sacar(100.0);
        conta1.exibirSaldo();
    }
}
