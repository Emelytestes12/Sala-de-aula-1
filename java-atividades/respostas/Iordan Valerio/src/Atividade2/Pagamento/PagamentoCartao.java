package Atividade2.Pagamento;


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

    @Override
    public void exibirComprovante() {
        super.exibirComprovante();
        System.out.println("Forma de pagamento: Cartão");
        System.out.println("Número de parcelas: " + numeroParcelas);
        System.out.println("Valor da parcela: R$ " + (getValor() / numeroParcelas));
    }
}

