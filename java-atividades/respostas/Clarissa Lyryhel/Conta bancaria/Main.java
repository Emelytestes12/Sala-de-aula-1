public class Main{
    public static void main(String [] args){
        contaBancaria conta1 = new contaBancaria();
        conta1.titular = "Clarissa";
        conta1.numeroConta = 1607;
        conta1.saldo = 1000.00;
        conta1.exibirInformacoes();
    }
}