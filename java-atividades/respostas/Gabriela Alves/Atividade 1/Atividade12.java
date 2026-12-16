public class Atividade12 {

    static class Produto {
        String nome;
        double preco;
        int quantidade;

        void adicionarEstoque(int quantidade) {
            if (quantidade > 0) {
                this.quantidade += quantidade;
                System.out.println("Produtos adicionados ao estoque!");
            } else {
                System.out.println("Quantidade inválida!");
            }
        }

        void retirarEstoque(int quantidade) {
            if (quantidade > 0 && quantidade <= this.quantidade) {
                this.quantidade -= quantidade;
                System.out.println("Produtos retirados do estoque!");
            } else {
                System.out.println("Quantidade inválida ou estoque insuficiente!");
            }
        }

        void mostrarEstoque() {
            System.out.println("Produto: " + nome);
            System.out.println("Preço: R$ " + preco);
            System.out.println("Quantidade em estoque: " + quantidade);
            System.out.println("----------------------");
        }
    }

    public static void main(String[] args) {

        Produto produto1 = new Produto();
        Produto produto2 = new Produto();

        produto1.nome = "Notebook";
        produto1.preco = 3000;
        produto1.quantidade = 10;

        produto2.nome = "Mouse";
        produto2.preco = 80;
        produto2.quantidade = 20;

        System.out.println("Estoque inicial:");

        produto1.mostrarEstoque();
        produto2.mostrarEstoque();

        System.out.println("Realizando operações:");

        produto1.adicionarEstoque(5);
        produto1.retirarEstoque(3);

        produto2.adicionarEstoque(10);
        produto2.retirarEstoque(5);

        System.out.println("\nEstoque atualizado:");

        produto1.mostrarEstoque();
        produto2.mostrarEstoque();

        System.out.println("Testando retirada inválida:");

        produto1.retirarEstoque(100);
    }
}