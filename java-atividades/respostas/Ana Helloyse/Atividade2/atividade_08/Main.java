public class Main {
    public static void main(String[] args) {
        PagamentoPix pix = new PagamentoPix(350.00, "maria@email.com");
        PagamentoCartao cartao = new PagamentoCartao(1200.00, 4);

        System.out.println("===== PIX =====");
        pix.processarPagamento();
        pix.exibirComprovante();

        System.out.println();
        System.out.println("===== CARTÃO =====");
        cartao.processarPagamento();
        cartao.exibirComprovante();
    }
}
