public class ContaBancaria {
    String titular;
    int numeroConta;
    double saldo;

    void depositar(double valor) {
        if (valor > 0) {
            saldo = saldo + valor;
            System.out.println("Depósito realizado com sucesso!");
        }

        else {
            System.out.println("Depósito não pôde ser realizado!");
        }
            
    }

    void sacar(double valor){
        if (saldo >= valor && valor > 0) {
            saldo = saldo - valor;
            System.out.println("Transação realizada com sucesso!");
        }

        else {
            System.out.println("Saldo insuficiente ou valor inválido!");
        }
    }

    void exibirSaldo() {
        System.out.println("Titular: " + titular);
        System.out.println("Número da conta: " + numeroConta);
        System.out.println("Saldo: R$ " + saldo);
    }
}
