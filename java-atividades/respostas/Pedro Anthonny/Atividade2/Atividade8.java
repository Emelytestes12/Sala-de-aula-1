//Atividade 8 — Sistema de Pagamentos

class Pagamento {
    private double valor;

    public Pagamento(double valor) {
        this.valor = valor;
    }

    public double getValor() {
        return valor;
    }

    public void processarPagamento() {
        System.out.println("Processando pagamento...");
    }

    public void exibirComprovante() {
        System.out.println("===== COMPROVANTE =====");
        System.out.printf("Valor: R$ %.2f%n", valor);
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
        super.exibirComprovante();
        System.out.println("Forma de pagamento: Pix");
        System.out.println("Chave Pix: " + chavePix);
        System.out.println("=======================");
    }
}

class PagamentoCartao extends Pagamento {
    private int numeroParcelas;

    public PagamentoCartao(double valor, int numeroParcelas) {
        super(valor);
        this.numeroParcelas = numeroParcelas >= 1 ? numeroParcelas : 1;
    }

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento via cartão realizado");
    }

    @Override
    public void exibirComprovante() {
        super.exibirComprovante();
        System.out.println("Forma de pagamento: Cartão");
        System.out.println("Parcelas: " + numeroParcelas);
        System.out.printf("Valor da parcela: R$ %.2f%n", getValor() / numeroParcelas);
        System.out.println("=======================");
    }
}

public class Atividade8 {
    public static void main(String[] args) {
        PagamentoPix pix = new PagamentoPix(250.00, "pedro@email.com");
        PagamentoCartao cartao = new PagamentoCartao(1200.00, 4);

        pix.processarPagamento();
        pix.exibirComprovante();

        cartao.processarPagamento();
        cartao.exibirComprovante();
    }
}