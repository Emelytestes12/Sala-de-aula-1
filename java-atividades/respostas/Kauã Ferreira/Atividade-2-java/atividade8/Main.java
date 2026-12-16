public class Main {
    public static void main(String[] args) {
        PagamentoPix p = new PagamentoPix(150, "ana@email.com");
        PagamentoCartao c = new PagamentoCartao(600, 3);
        p.realizarPagamento(); p.exibirComprovante();
        c.realizarPagamento(); c.exibirComprovante();
    }
}
