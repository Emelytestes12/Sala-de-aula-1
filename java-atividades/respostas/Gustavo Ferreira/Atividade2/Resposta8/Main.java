package Resposta8;

// Main.java
public class Main {
    public static void main(String[] args) {
        PagamentoPix pix = new PagamentoPix(199.90, "financeiro@empresa.com.br");
        PagamentoCartao cartao = new PagamentoCartao(840.00, 6);

        System.out.println("=== Pagamento Pix ===");
        pix.processarPagamento();
        pix.exibirComprovante();

        System.out.println("\n=== Pagamento Cartão ===");
        cartao.processarPagamento();
        cartao.exibirComprovante();
    }
}
