public class Main {
    public static void main(String[] args) {
        PagamentoPix pix = new PagamentoPix(150, "karla@email.com");
        PagamentoCartao cartao = new PagamentoCartao(600, 3);

        pix.exibirComprovante();
        cartao.exibirComprovante();
    }
}
