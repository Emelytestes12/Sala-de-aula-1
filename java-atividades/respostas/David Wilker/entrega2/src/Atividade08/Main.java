package Atividade08;
public class Main {
    public static void main(String[] args) {
        PagamentoPix pix = new PagamentoPix(150.00, "contato@empresa.com");
        PagamentoCartao cartao = new PagamentoCartao(900.00, 3);

        pix.processarPagamento();
        pix.exibirComprovante();

        cartao.processarPagamento();
        cartao.exibirComprovante();
    }
}
