public class Main {
    public static void main(String[] args) {
        PagamentoPix pix = new PagamentoPix(150, "exemplo@pix.com");
        pix.realizarPagamento();
        pix.exibirComprovante();
        System.out.println();

        PagamentoCartao cartao = new PagamentoCartao(600, 3);
        cartao.realizarPagamento();
        cartao.exibirComprovante();
        System.out.println();

    }
}
