public class PagamentoCartao extends Pagamento {
    private int numeroParcelas;

    public PagamentoCartao(double valor, int numeroParcelas) {
        super(valor);
        this.numeroParcelas = numeroParcelas;
    }

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento via cartão realizado");
    }

    public void exibirComprovante() {
        System.out.println("=== Comprovante Cartão ===");
        super.exibirComprovante();
        System.out.println("Número de parcelas: " + numeroParcelas);
        System.out.printf("Valor por parcela: R$ %.2f%n", getValor() / numeroParcelas);
        processarPagamento();
        System.out.println("-----------------------");
    }
}
