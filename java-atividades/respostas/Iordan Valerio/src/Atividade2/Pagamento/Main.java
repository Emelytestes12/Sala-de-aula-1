package Atividade2.Pagamento;


public class Main {

    public static void main(String[] args) {

        PagamentoPix pix = new PagamentoPix(150.00, "usuario@email.com");

        PagamentoCartao cartao = new PagamentoCartao(300.00, 3);

        // Pagamento via Pix
        pix.processarPagamento();
        pix.exibirComprovante();

        System.out.println();

        // Pagamento via cartão
        cartao.processarPagamento();
        cartao.exibirComprovante();
    }
}
