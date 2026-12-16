public class PagamentoCartao extends Pagamento {
    private int numeroParcelas;

    public PagamentoCartao(double valor, int numeroParcelas) {
        super(valor);
        if (numeroParcelas <= 0) throw new IllegalArgumentException("Parcelas devem ser positivas.");
        this.numeroParcelas = numeroParcelas;
    }

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento via cartão realizado");
    }

    @Override
    public void exibirComprovante() {
        System.out.println("=== COMPROVANTE CARTÃO ===");
        super.exibirComprovante();
        System.out.println("Parcelas: " + numeroParcelas);
    }
}
