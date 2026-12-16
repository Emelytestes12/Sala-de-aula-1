public class Produto {
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = Math.max(0, quantidade);
    }

    public void adicionarEstoque(int quantidade) {
        if (quantidade > 0) {
            this.quantidade += quantidade;
        } else {
            System.out.println("Quantidade para adicionar deve ser positiva.");
        }
    }

    public void retirarEstoque(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("Quantidade para retirar deve ser positiva.");
        } else if (quantidade > this.quantidade) {
            System.out.println("Estoque insuficiente.");
        } else {
            this.quantidade -= quantidade;
        }
    }

    public void mostrarEstoque() {
        System.out.printf("Produto: %s%nPreco: R$ %.2f%nQuantidade em estoque: %d%n%n",
                nome, preco, quantidade);
    }
}
