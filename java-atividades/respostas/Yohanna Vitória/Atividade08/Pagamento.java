public class Pagamento {
    private double valor;

    public Pagamento(double valor) {
        this.valor = valor;
    }

    public void processarPagamento() {
        System.out.println("Pagamento em processamento...");
    }

    public void exibirComprovante() {
        System.out.printf("Valor do pagamento: R$ %.2f%n", valor);
    }

    public double getValor() { return valor; }
}
s