public class Main {
    public static void main(String[] args) {
        PagamentoPix pix = new PagamentoPix(250.00, "joao@email.com");
        PagamentoCartao cartao = new PagamentoCartao(1500.00, 6);

        pix.exibirComprovante();
        cartao.exibirComprovante();
    }
}
