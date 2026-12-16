public class PagamentoCartao extends Pagamento {
    private int numeroParcelas;

    public PagamentoCartao(double valor, int numeroParcelas) {
        super(valor);
        this.numeroParcelas = Math.max(1, numeroParcelas);
    }

    public int getNumeroParcelas() { return numeroParcelas; }

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento via cartão realizado");
    }

    @Override
    public void exibirComprovante() {
        System.out.println("=== COMPROVANTE CARTÃO ===");
        super.exibirComprovante();
        System.out.println("Parcelas: " + numeroParcelas);
        System.out.printf("Valor por parcela: R$ %.2f%n", getValor() / numeroParcelas);
    }
}
