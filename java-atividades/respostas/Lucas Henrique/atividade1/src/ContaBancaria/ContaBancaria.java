package ContaBancaria;
import java.util.Scanner;

public class ContaBancaria {
    private static final Scanner SCANNER = new Scanner(System.in);

    String titular;
    int numeroConta;
    double saldo;

    void depositar () {
        System.out.println("Digite o valor para depositar: ");
        double valor = SCANNER.nextDouble();

        this.saldo += valor;    
    }

    void sacar() {
        System.out.println("Digite o valor para sacar: ");
        double valor = SCANNER.nextDouble();
        if(valor > this.saldo) {
            System.out.println("Invalidado. O valor solicitado excede o valor no saldo.");
        } else {
            this.saldo -= valor;    
        }

    }
    void exibirSaldo() {
        System.out.println("Valor atual do saldo: R$" + this.saldo);
    }
}
