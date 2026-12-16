public class Main {
    public static void main(String[] args) {
        PagamentoPix pix = new PagamentoPix(150, "cliente@exemplo.com");
        PagamentoCartao cartao = new PagamentoCartao(600, 3);

        pix.realizarPagamento();
        pix.exibirComprovante();
        System.out.println();
        cartao.realizarPagamento();
        cartao.exibirComprovante();
    }
}
