public class Atividade8 {

    public static void main(String[] args) {

        PagamentoPix pagamento1 = new PagamentoPix(150, "joao@email.com");

        PagamentoCartao pagamento2 = new PagamentoCartao(300, 3);

        pagamento1.processarPagamento();
        pagamento1.exibirComprovante();

        System.out.println();

        pagamento2.processarPagamento();
        pagamento2.exibirComprovante();

    }
}

class Pagamento {

    private double valor;

    public Pagamento(double valor) {
        this.valor = valor;
    }

    public void processarPagamento() {
        System.out.println("Processando pagamento...");
    }

    public void exibirComprovante() {
        System.out.println("Valor do pagamento: R$ " + valor);
    }

    public double getValor() {
        return valor;
    }
}

class PagamentoPix extends Pagamento {

    private String chavePix;

    public PagamentoPix(double valor, String chavePix) {
        super(valor);
        this.chavePix = chavePix;
    }

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento via Pix realizado");
    }

    @Override
    public void exibirComprovante() {
        System.out.println("=== PAGAMENTO PIX ===");
        super.exibirComprovante();
        System.out.println("Chave Pix: " + chavePix);
    }
}

class PagamentoCartao extends Pagamento {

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
        System.out.println("=== PAGAMENTO CARTAO ===");
        super.exibirComprovante();
        System.out.println("Numero de parcelas: " + numeroParcelas);
        System.out.println("Valor por parcela: R$ " + (getValor() / numeroParcelas));
    }
}