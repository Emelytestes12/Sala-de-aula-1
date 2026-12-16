package atividade08;

public class Main {
    public static void main(String[] args) {
        PagamentoPix pix = new PagamentoPix(1000.00, "luizao@email.com");
        PagamentoCartao cartao = new PagamentoCartao(600.00, 3);

        pix.processarPagamento();
        pix.exibirComprovante();
        System.out.println();
        cartao.processarPagamento();
        cartao.exibirComprovante();
    }
}
