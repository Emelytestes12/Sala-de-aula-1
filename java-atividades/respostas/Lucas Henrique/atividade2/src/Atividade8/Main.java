package Atividade8;

public class Main {
    public static void main(String[] args) {
        PagamentoPix pix1 = new PagamentoPix(150.00, "email@exemplo.com");
        pix1.processarPagamento();
        pix1.exibirComprovante();

        System.out.println();

        PagamentoCartao cartao1 = new PagamentoCartao(1200.00, 3);
        cartao1.processarPagamento();
        cartao1.exibirComprovante();
    }
}
